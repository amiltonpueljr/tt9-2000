// Added in the TT9 2000 (https://github.com/amiltonpueljr/tt9-2000), 2026. See TT9-2000.md.
package io.github.sspanak.tt9.ui.main.keys;

import android.content.Context;
import android.util.AttributeSet;

import io.github.sspanak.tt9.commands.CmdNextLanguage;
import io.github.sspanak.tt9.ui.Vibration;

/**
 * The "0" key, placed in the bottom row like a regular spacebar. Always visible: space in text
 * modes, 0 in 123 mode. Holding it in a text mode changes the language (the globe in the corner).
 */
public class SoftKeyBottomSpace extends SoftKeyNumber0 {
	private final CmdNextLanguage nextLanguage = new CmdNextLanguage();
	public SoftKeyBottomSpace(Context context) { super(context); }
	public SoftKeyBottomSpace(Context context, AttributeSet attrs) { super(context, attrs); }
	public SoftKeyBottomSpace(Context context, AttributeSet attrs, int defStyleAttr) { super(context, attrs, defStyleAttr); }

	@Override
	protected boolean shouldHide() {
		return false;
	}

	@Override
	protected String getHoldText() {
		// TT9 2000: no small "0" in the corner of the space bar; keep "+" hints for phone fields
		// and no "+%$" in 123 mode (there is a separate "+" key there)
		final String text = super.getHoldText();
		return text != null && (text.equals(getLocalizedNumber(getNumber())) || text.equals("+%$")) ? null : text;
	}

	private boolean canChangeLanguage() {
		return
			tt9 != null
			&& !tt9.isInputModeNumeric()
			&& !isFnPanelOn()
			&& tt9.getSettings().areEnabledLanguagesMoreThanN(1)
			&& nextLanguage.isAvailable(tt9);
	}

	@Override
	public boolean isHoldEnabled() {
		return canChangeLanguage() || super.isHoldEnabled();
	}

	@Override
	protected void handleHold() {
		if (!canChangeLanguage()) {
			super.handleHold();
			return;
		}

		preventRepeat();
		if (nextLanguage.run(tt9)) {
			vibrate(Vibration.getHoldVibration());
		}
	}

	@Override
	protected int getCornerIcon(int position) {
		if (position == ICON_POSITION_TOP_RIGHT && canChangeLanguage()) {
			return nextLanguage.getIcon();
		}
		return super.getCornerIcon(position);
	}

	@Override
	public void render() {
		resetIconCache();
		super.render();
	}
}
