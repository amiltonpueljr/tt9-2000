// Added in the TT9 2000 (https://github.com/amiltonpueljr/tt9-2000), 2026. See TT9-2000.md.
package io.github.sspanak.tt9.ui.main.keys;

import android.content.Context;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;

import androidx.annotation.NonNull;

import io.github.sspanak.tt9.R;
import io.github.sspanak.tt9.preferences.settings.SettingsStore;

/**
 * Enter key: shows what it will do in the current field ("Next", "Send", "Go"...), or a
 * "↵" icon when it types a new line.
 */
public class SoftKeyActionEnter extends SoftKeyOk {
	private static final String NEW_LINE = "";

	public SoftKeyActionEnter(Context context) { super(context); }
	public SoftKeyActionEnter(Context context, AttributeSet attrs) { super(context, attrs); }
	public SoftKeyActionEnter(Context context, AttributeSet attrs, int defStyleAttr) { super(context, attrs, defStyleAttr); }

	@Override
	protected void initColors(@NonNull SettingsStore settings) {
		super.initColors(settings);
		centralIconColor = textColor;
	}

	@Override
	protected int getCentralIcon() {
		return NEW_LINE.equals(getTitle()) ? R.drawable.ic_enter_newline : -1;
	}

	@Override
	public void render() {
		setMaxLines(1);
		resetIconCache();
		super.render();
	}

	@Override
	protected String getTitle() {
		final EditorInfo field = tt9 != null ? tt9.getCurrentInputEditorInfo() : null;
		if (field == null) {
			return super.getTitle();
		}

		if (field.actionLabel != null && field.actionLabel.length() > 0) {
			return field.actionLabel.toString();
		}

		if ((field.imeOptions & EditorInfo.IME_FLAG_NO_ENTER_ACTION) != 0) {
			return NEW_LINE;
		}

		final int label = switch (field.imeOptions & EditorInfo.IME_MASK_ACTION) {
			case EditorInfo.IME_ACTION_GO -> R.string.enter_action_go;
			case EditorInfo.IME_ACTION_NEXT -> R.string.enter_action_next;
			case EditorInfo.IME_ACTION_PREVIOUS -> R.string.enter_action_previous;
			case EditorInfo.IME_ACTION_SEARCH -> R.string.enter_action_search;
			case EditorInfo.IME_ACTION_SEND -> R.string.enter_action_send;
			case EditorInfo.IME_ACTION_DONE -> R.string.enter_action_done;
			default -> 0;
		};

		return label != 0 ? getContext().getString(label) : NEW_LINE;
	}

	/**
	 * Shrink long labels ("Próximo", "Anterior"...) so they fit on one line, also when the key is
	 * narrower in 123 mode.
	 */
	@Override
	protected float getTitleScale() {
		final String title = getTitle();
		final int length = title != null ? title.length() : 0;
		final float maxChars = tt9 != null && tt9.isInputModeNumeric() ? 4.5f : 8f;
		return super.getTitleScale() * (length > maxChars ? maxChars / length : 1);
	}
}
