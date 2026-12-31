// Added in the TT9 2000 (https://github.com/amiltonpueljr/tt9-2000), 2026. See TT9-2000.md.
package io.github.sspanak.tt9.ui.main;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Collections;
import java.util.List;

import io.github.sspanak.tt9.R;
import io.github.sspanak.tt9.ime.TraditionalT9;
import io.github.sspanak.tt9.preferences.settings.SettingsStore;
import io.github.sspanak.tt9.ui.Vibration;

/**
 * The panel with special characters and emojis: a row of tabs and a scrollable grid. It replaces
 * the top bar and the keys, and stays open until "Abc" is pressed, so that several characters can
 * be typed in a row.
 */
class SymbolsPanel {
	private static final int COLUMNS = 8;

	private final TraditionalT9 tt9;
	private final LinearLayout tabs;
	private final RecyclerView grid;
	private final TextView emptyHint;
	private final EmojiUsage usage;
	private final SymbolsAdapter adapter = new SymbolsAdapter();
	private final Vibration vibration;

	private int cellHeight = 0;
	private int currentTab = 0;


	SymbolsPanel(@NonNull TraditionalT9 tt9, @NonNull View view) {
		this.tt9 = tt9;
		tabs = view.findViewById(R.id.symbols_tabs);
		grid = view.findViewById(R.id.symbols_grid);
		emptyHint = view.findViewById(R.id.symbols_empty_hint);
		usage = new EmojiUsage(tt9);
		vibration = new Vibration(tt9.getSettings(), view);

		grid.setLayoutManager(new GridLayoutManager(view.getContext(), COLUMNS));
		grid.setAdapter(adapter);
		grid.setItemAnimator(null);
	}


	/**
	 * Opens the last used tab and applies the current colors and key height.
	 */
	void render(int keyHeight) {
		cellHeight = keyHeight;
		// leave space for the last row to be scrolled above the "Abc" and Backspace keys
		grid.setPadding(0, 0, 0, keyHeight);
		tabs.setBackgroundColor(tt9.getSettings().getTopBarBackground());
		emptyHint.setTextColor(tt9.getSettings().getKeyboardTextColor());
		createTabs();
		selectTab(Math.max(0, Math.min(usage.getLastTab(), SymbolsCollection.getCount() - 1)));
	}


	private void createTabs() {
		tabs.removeAllViews();

		final String[] names = tabs.getResources().getStringArray(R.array.symbols_tabs);
		for (int i = 0; i < SymbolsCollection.getCount(); i++) {
			final int index = i;
			final View tab = i == SymbolsCollection.TAB_MOST_USED ? createHistoryIcon() : createTextIcon(i);
			tab.setContentDescription(i < names.length ? names[i] : null);
			tab.setOnClickListener(v -> {
				vibration.vibrate();
				selectTab(index);
			});
			tabs.addView(tab, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1));
		}
	}


	@NonNull
	private View createTextIcon(int index) {
		final TextView icon = createCell(tabs.getContext(), 18);
		icon.setText(SymbolsCollection.getIcon(index));
		return icon;
	}


	@NonNull
	private View createHistoryIcon() {
		final ImageView icon = new ImageView(tabs.getContext());
		icon.setImageResource(R.drawable.ic_history);
		icon.setColorFilter(tt9.getSettings().getKeyboardTextColor());
		icon.setScaleType(ImageView.ScaleType.CENTER);
		return icon;
	}


	private void selectTab(int index) {
		currentTab = index;
		usage.setLastTab(index);
		for (int i = 0; i < tabs.getChildCount(); i++) {
			final boolean isSelected = i == currentTab;
			final View tab = tabs.getChildAt(i);
			tab.setSelected(isSelected);
			tab.setAlpha(isSelected ? 1 : 0.55f);
			tab.setBackground(isSelected ? getUnderline() : null);
		}

		// The most used emojis are only sorted here, so they do not move while the user is tapping.
		final boolean isMostUsed = index == SymbolsCollection.TAB_MOST_USED;
		final List<String> items = isMostUsed ? usage.getMostUsed() : SymbolsCollection.get(index);
		emptyHint.setVisibility(items.isEmpty() ? View.VISIBLE : View.GONE);
		adapter.setItems(items);
		grid.scrollToPosition(0);
	}


	@NonNull
	private LayerDrawable getUnderline() {
		final LayerDrawable underline = new LayerDrawable(new ColorDrawable[] {
			new ColorDrawable(tt9.getSettings().getKeyboardTextColor())
		});
		underline.setLayerGravity(0, Gravity.BOTTOM);
		underline.setLayerHeight(0, Math.round(2 * tabs.getResources().getDisplayMetrics().density));
		return underline;
	}


	@NonNull
	private TextView createCell(@NonNull Context context, int textSizeDp) {
		final SettingsStore settings = tt9.getSettings();
		final TextView cell = new TextView(context);
		cell.setGravity(Gravity.CENTER);
		cell.setMaxLines(1);
		cell.setTextColor(settings.getKeyboardTextColor());
		cell.setTextSize(TypedValue.COMPLEX_UNIT_DIP, textSizeDp);
		return cell;
	}


	private void type(@NonNull String text) {
		vibration.vibrate();
		if (tt9.onText(text, true)) {
			tt9.onText(text, false);
		} else {
			// 123 mode only accepts digits and ASCII punctuation, but in this panel, the user has
			// explicitly selected the character.
			tt9.getTextField().setText(text);
		}

		if (currentTab != SymbolsCollection.TAB_SYMBOLS) {
			usage.add(text);
		}
	}


	private class SymbolsAdapter extends RecyclerView.Adapter<SymbolsAdapter.Holder> {
		@NonNull private List<String> items = Collections.emptyList();

		class Holder extends RecyclerView.ViewHolder {
			Holder(@NonNull TextView view) { super(view); }
		}

		void setItems(@NonNull List<String> newItems) {
			items = newItems;
			// drop the old cells, because the colors or the height may have changed
			grid.setAdapter(this);
		}

		@Override
		public int getItemCount() {
			return items.size();
		}

		@NonNull
		@Override
		public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
			final TextView cell = createCell(parent.getContext(), 22);
			cell.setLayoutParams(new RecyclerView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, cellHeight));
			cell.setBackground(new RippleDrawable(
				ColorStateList.valueOf(tt9.getSettings().getSuggestionSelectedBackground()),
				null,
				new ColorDrawable(0xFFFFFFFF)
			));
			return new Holder(cell);
		}

		@Override
		public void onBindViewHolder(@NonNull Holder holder, int position) {
			final String text = items.get(position);
			final TextView cell = (TextView) holder.itemView;
			cell.setText(text);
			cell.setTextSize(TypedValue.COMPLEX_UNIT_DIP, SymbolsCollection.isEmoticon(text) ? 15 : 22);
			cell.setOnClickListener(v -> type(text));
		}
	}
}
