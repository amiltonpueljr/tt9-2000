// Added in the TT9 2000 (https://github.com/amiltonpueljr/tt9-2000), 2026. See TT9-2000.md.
package io.github.sspanak.tt9.ui.main.keys;

import android.content.Context;
import android.util.AttributeSet;

import io.github.sspanak.tt9.commands.CmdShowSettings;
import io.github.sspanak.tt9.ime.modes.InputMode;
import io.github.sspanak.tt9.ui.Vibration;

/**
 * "123" key: tap switches between numbers and the last text mode (T9 or abc).
 * Holding it opens the settings (the gear in the corner). The language is changed
 * by holding the space bar.
 */
public class SoftKey123Toggle extends SoftKeyLF4 {
	private static int lastTextMode = InputMode.MODE_PREDICTIVE;
	private final CmdShowSettings showSettings = new CmdShowSettings();

	public SoftKey123Toggle(Context context) { super(context); }
	public SoftKey123Toggle(Context context, AttributeSet attrs) { super(context, attrs); }
	public SoftKey123Toggle(Context context, AttributeSet attrs, int defStyleAttr) { super(context, attrs, defStyleAttr); }

	@Override
	protected boolean handleRelease() {
		if (tt9 == null || !notSwiped()) {
			return false;
		}

		if (tt9.isInputModeNumeric()) {
			tt9.setInputMode(lastTextMode);
			if (tt9.isInputModeNumeric()) {
				// the previous text mode is not allowed in this field, fall back to cycling
				return super.handleRelease();
			}
		} else {
			lastTextMode = tt9.getInputMode().getId();
			tt9.setInputMode(InputMode.MODE_123);
			if (!tt9.isInputModeNumeric()) {
				return super.handleRelease();
			}
		}

		tt9.forceShowWindow();
		return true;
	}

	@Override
	protected String getTitle() {
		if (tt9 == null) {
			return "123";
		}
		return tt9.isInputModeNumeric() ? "abc" : "123";
	}

	@Override
	protected void handleHold() {
		preventRepeat();
		if (showSettings.isAvailable(tt9) && showSettings.run(tt9)) {
			vibrate(Vibration.getHoldVibration());
		}
	}

	@Override
	public boolean isHoldEnabled() {
		return showSettings.isAvailable(tt9);
	}

	@Override
	protected int getCornerIcon(int position) {
		return position == ICON_POSITION_TOP_RIGHT ? showSettings.getIcon() : -1;
	}
}
