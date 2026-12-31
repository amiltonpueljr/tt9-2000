// Added in the TT9 2000 (https://github.com/amiltonpueljr/tt9-2000), 2026. See TT9-2000.md.
package io.github.sspanak.tt9.ui.main;

import android.content.Context;
import android.content.SharedPreferences;

import androidx.annotation.NonNull;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Counts how many times each emoji was selected in the symbols panel and remembers the last tab.
 * The data is only stored on the phone.
 */
class EmojiUsage {
	private static final String FILE_NAME = "symbols_panel";
	private static final String KEY_LAST_TAB = "last_tab";
	private static final String COUNT_PREFIX = "count_";

	@NonNull private final SharedPreferences prefs;


	EmojiUsage(@NonNull Context context) {
		prefs = context.getSharedPreferences(FILE_NAME, Context.MODE_PRIVATE);
	}


	void add(@NonNull String emoji) {
		final String key = COUNT_PREFIX + emoji;
		prefs.edit().putInt(key, prefs.getInt(key, 0) + 1).apply();
	}


	/**
	 * Returns all used emojis, the most used ones first. The ones used equally are in a fixed order,
	 * so that they do not move around.
	 */
	@NonNull
	List<String> getMostUsed() {
		final Map<String, Integer> counts = new HashMap<>();
		for (Map.Entry<String, ?> entry : prefs.getAll().entrySet()) {
			if (entry.getKey().startsWith(COUNT_PREFIX) && entry.getValue() instanceof Integer count) {
				counts.put(entry.getKey().substring(COUNT_PREFIX.length()), count);
			}
		}

		final List<String> emojis = new ArrayList<>(counts.keySet());
		emojis.sort((a, b) -> {
			final int byCount = Integer.compare(counts.getOrDefault(b, 0), counts.getOrDefault(a, 0));
			return byCount != 0 ? byCount : b.compareTo(a);
		});
		return emojis;
	}


	int getLastTab() {
		return prefs.getInt(KEY_LAST_TAB, 0);
	}


	void setLastTab(int tab) {
		prefs.edit().putInt(KEY_LAST_TAB, tab).apply();
	}
}
