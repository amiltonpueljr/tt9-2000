// Added in the TT9 2000 (https://github.com/amiltonpueljr/tt9-2000), 2026. See TT9-2000.md.
package io.github.sspanak.tt9.ui.main;

import android.graphics.Paint;

import androidx.annotation.NonNull;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;

/**
 * The contents of the symbols panel. Emojis the phone cannot draw are left out.
 */
class SymbolsCollection {
	private static final String TEXT_STYLE = "\uFE0E";
	private static final String EMOJI_STYLE = "\uFE0F";

	private static final String SYMBOLS =
		". , - ? ! @ _ / ( ) & : ; \" + % = # * ' § £ $ ¥ € ¢ < > ^ ~ [ ] { } \\ | ` ´ ¨ "
		+ "° ª º ¹ ² ³ ½ ¼ ¾ « » “ ” ‘ ’ „ … • · – — ¿ ¡ © ® ™ ¶ † ± × ÷ ≠ ≈ ≤ ≥ ∞ √ π µ Ω ∑ ← ↑ → ↓ ↔ "
		+ ":-) ;-) :-( :-D :-P :-O :-* :-| :-/ :'( <3 ^_^";

	static final int TAB_SYMBOLS = 0;
	static final int TAB_MOST_USED = 1;

	// the "most used" tab has a drawable instead
	private static final String[] ICONS = {"&#", "", "☺", "☘", "♨", "✈", "♫", "☎", "♥", "⚑"};

	private static final String FACES_EXTRA = "❤ ☝ ✌ ✊ ✋ ✍";
	private static final String SIGNS =
		"❤ 🧡 💛 💚 💙 💜 🖤 🤍 🤎 💔 ❣ 💕 💞 💓 💗 💖 💘 💝 ✅ ❌ ❎ ⭕ ⛔ 🚫 ❗ ❕ ❓ ❔ ⚠ ♻ 💯 💢 💤 "
		+ "🔴 🟠 🟡 🟢 🔵 🟣 🟤 ⚫ ⚪ 🟥 🟧 🟨 🟩 🟦 🟪 🟫 ⬛ ⬜ ➕ ➖ ➗ ✖ ✔ ▶ ⏸ ⏹ ⏺ ⏭ ⏮ ⏩ ⏪ 🔀 🔁 🔂 🔼 🔽 "
		+ "🔄 🔙 🔚 🔛 🔜 🔝 🆗 🆕 🆓 🆒 🆘 🆙 🅰 🅱 🅾 🅿 ℹ ♿ 🚻 🚹 🚺 🚼 🚾 🛗 🔞 📵 🚭 🚯 🚱 🚳 🚷 "
		+ "♈ ♉ ♊ ♋ ♌ ♍ ♎ ♏ ♐ ♑ ♒ ♓ ⛎";

	// pairs of first and last code point
	private static final int[] FACES = {
		0x1F600, 0x1F644, 0x1F910, 0x1F917, 0x1F920, 0x1F92F, 0x1F970, 0x1F97A, 0x1F9D0, 0x1F9D0, 0x1FAE0, 0x1FAE8,
		0x1F645, 0x1F64F, 0x1F440, 0x1F440, 0x1F442, 0x1F450, 0x1F44A, 0x1F44F, 0x1F590, 0x1F590, 0x1F595, 0x1F596,
		0x1F90C, 0x1F90C, 0x1F90F, 0x1F90F, 0x1F918, 0x1F91F, 0x1F932, 0x1F932, 0x1FAF0, 0x1FAF6, 0x1F4AA, 0x1F4AA,
		0x1F466, 0x1F47D, 0x1F47F, 0x1F480, 0x1F4A9, 0x1F4A9, 0x1F481, 0x1F487, 0x1F926, 0x1F926, 0x1F937, 0x1F937,
		0x1F930, 0x1F936, 0x1F9D1, 0x1F9DD, 0x1F48B, 0x1F48F, 0x1F491, 0x1F491,
	};
	private static final int[] NATURE = {
		0x1F400, 0x1F43E, 0x1F980, 0x1F9AE, 0x1FAB0, 0x1FABA, 0x1F330, 0x1F335, 0x1F337, 0x1F343, 0x1F490, 0x1F490,
		0x1F300, 0x1F30C, 0x1F30D, 0x1F320, 0x1F324, 0x1F32C, 0x2600, 0x2604, 0x26C4, 0x26C5, 0x2614, 0x2614, 0x26A1, 0x26A1,
		0x2744, 0x2744, 0x2728, 0x2728, 0x2B50, 0x2B50, 0x1F525, 0x1F525, 0x1F4A5, 0x1F4A7, 0x1F4AB, 0x1F4AB,
	};
	private static final int[] FOOD = {
		0x1F345, 0x1F37F, 0x1F32D, 0x1F32F, 0x1F950, 0x1F96F, 0x1F9C0, 0x1F9CB, 0x1FAD0, 0x1FAD9, 0x2615, 0x2615, 0x1F382, 0x1F382,
	};
	private static final int[] TRAVEL = {
		0x1F680, 0x1F6A5, 0x1F6B2, 0x1F6B2, 0x1F6E0, 0x1F6E5, 0x1F6E9, 0x1F6E9, 0x1F6EB, 0x1F6EC, 0x1F6F3, 0x1F6FC,
		0x2708, 0x2708, 0x26F5, 0x26F5, 0x26FD, 0x26FD, 0x26F2, 0x26F2, 0x26FA, 0x26FA, 0x1F3D4, 0x1F3DF, 0x1F3E0, 0x1F3F0, 0x1F5FA, 0x1F5FF,
	};
	private static final int[] ACTIVITIES = {
		0x1F380, 0x1F381, 0x1F383, 0x1F393, 0x1F3A0, 0x1F3C6, 0x1F3C8, 0x1F3D3, 0x1F3F8, 0x1F3FA, 0x26BD, 0x26BE,
		0x1F93A, 0x1F93A, 0x1F93C, 0x1F93E, 0x1F945, 0x1F945, 0x1F947, 0x1F94F, 0x1F9E9, 0x1F9E9, 0x1F483, 0x1F483, 0x1F57A, 0x1F57A,
	};
	private static final int[] OBJECTS = {
		0x231A, 0x231B, 0x23F0, 0x23F0, 0x260E, 0x260E, 0x1F451, 0x1F465, 0x1F484, 0x1F484, 0x1F489, 0x1F48A, 0x1F48C, 0x1F48E,
		0x1F4A1, 0x1F4A3, 0x1F4AC, 0x1F4AD, 0x1F4B0, 0x1F4F4, 0x1F4F6, 0x1F4FD, 0x1F507, 0x1F517, 0x1F526, 0x1F52E,
		0x1F56F, 0x1F570, 0x1F576, 0x1F576, 0x1F58A, 0x1F58D, 0x1F5A5, 0x1F5A5, 0x1F5A8, 0x1F5A8, 0x1F5B1, 0x1F5B2,
		0x1F6AA, 0x1F6AA, 0x1F6BD, 0x1F6BD, 0x1F6BF, 0x1F6C1, 0x1F6CB, 0x1F6D2, 0x2702, 0x2702, 0x2709, 0x2709, 0x270F, 0x270F,
	};


	static int getCount() {
		return ICONS.length;
	}


	@NonNull
	static String getIcon(int tab) {
		return tab == TAB_SYMBOLS ? ICONS[tab] : ICONS[tab] + TEXT_STYLE;
	}


	static boolean isEmoticon(@NonNull String text) {
		return text.length() > 1 && text.charAt(0) < 128;
	}


	/**
	 * Returns the fixed contents of a tab. For TAB_MOST_USED, see EmojiUsage.
	 */
	@NonNull
	static List<String> get(int tab) {
		return switch (tab) {
			case TAB_SYMBOLS -> Arrays.asList(SYMBOLS.split(" "));
			case 2 -> join(fromRanges(FACES), fromList(FACES_EXTRA));
			case 3 -> fromRanges(NATURE);
			case 4 -> fromRanges(FOOD);
			case 5 -> fromRanges(TRAVEL);
			case 6 -> fromRanges(ACTIVITIES);
			case 7 -> fromRanges(OBJECTS);
			case 8 -> fromList(SIGNS);
			default -> getFlags();
		};
	}


	@NonNull
	private static List<String> join(@NonNull List<String> first, @NonNull List<String> second) {
		first.addAll(second);
		return first;
	}


	@NonNull
	private static List<String> fromRanges(@NonNull int[] ranges) {
		final Paint paint = new Paint();
		final List<String> list = new ArrayList<>();
		for (int i = 0; i + 1 < ranges.length; i += 2) {
			for (int codePoint = ranges[i]; codePoint <= ranges[i + 1]; codePoint++) {
				addEmoji(list, new String(Character.toChars(codePoint)), paint);
			}
		}
		return list;
	}


	@NonNull
	private static List<String> fromList(@NonNull String emojis) {
		final Paint paint = new Paint();
		final List<String> list = new ArrayList<>();
		for (String emoji : emojis.split(" ")) {
			addEmoji(list, emoji, paint);
		}
		return list;
	}


	/**
	 * Characters that exist both as text and as an emoji need a suffix to appear as an emoji.
	 */
	private static void addEmoji(@NonNull List<String> list, @NonNull String emoji, @NonNull Paint paint) {
		if (paint.hasGlyph(emoji + EMOJI_STYLE)) {
			list.add(emoji + EMOJI_STYLE);
		} else if (paint.hasGlyph(emoji)) {
			list.add(emoji);
		}
	}


	@NonNull
	private static List<String> getFlags() {
		final Paint paint = new Paint();
		final LinkedHashSet<String> countries = new LinkedHashSet<>(Arrays.asList("BR", "PT", "US", "GB"));
		countries.addAll(Arrays.asList(Locale.getISOCountries()));

		final List<String> list = new ArrayList<>();
		for (String country : countries) {
			final String flag =
				new String(Character.toChars(0x1F1E6 + country.charAt(0) - 'A'))
				+ new String(Character.toChars(0x1F1E6 + country.charAt(1) - 'A'));
			if (paint.hasGlyph(flag)) {
				list.add(flag);
			}
		}
		return list;
	}
}
