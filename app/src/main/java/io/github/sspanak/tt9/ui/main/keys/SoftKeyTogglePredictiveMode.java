// Modified in the TT9 2000 (https://github.com/amiltonpueljr/tt9-2000), 2026: pencil icon, types a space in 123 mode. See TT9-2000.md.
package io.github.sspanak.tt9.ui.main.keys;

import android.content.Context;
import android.util.AttributeSet;

import io.github.sspanak.tt9.R;
import io.github.sspanak.tt9.commands.CmdTogglePredictiveMode;
import io.github.sspanak.tt9.ime.modes.InputModeKind;
import io.github.sspanak.tt9.util.chars.Characters;

/**
 * TT9 2000: a pencil icon. Full pencil = predictive (T9), crossed pencil = abc (multi-tap).
 * In 123 mode it becomes a space key.
 */
public class SoftKeyTogglePredictiveMode extends BaseSoftKeyWithIcons {
	private final CmdTogglePredictiveMode toggleMode = new CmdTogglePredictiveMode();

	public SoftKeyTogglePredictiveMode(Context context) { super(context); }
	public SoftKeyTogglePredictiveMode(Context context, AttributeSet attrs) { super(context, attrs); }
	public SoftKeyTogglePredictiveMode(Context context, AttributeSet attrs, int defStyleAttr) { super(context, attrs, defStyleAttr); }

	private boolean isSpaceKey() {
		return tt9 != null && tt9.isInputModeNumeric();
	}

	@Override
	protected boolean handleRelease() {
		if (isSpaceKey()) {
			return tt9.onText(" ", false);
		}
		return toggleMode.run(tt9);
	}

	@Override
	protected String getTitle() {
		return isSpaceKey() ? Characters.SPACE : ""; // "" clears the space title when leaving 123 mode
	}

	@Override
	protected float getTitleScale() {
		return 1.3f * Math.min(1, getTT9Height()) * getScreenSizeScale();
	}

	@Override
	protected String getAccessibilityText() {
		return toggleMode.getName(tt9);
	}

	@Override
	protected int getCentralIcon() {
		if (isSpaceKey()) {
			return -1;
		}
		if (tt9 != null && !tt9.isInputModeNumeric() && !InputModeKind.isPredictive(tt9.getInputMode())) {
			return R.drawable.ic_pencil_off;
		}
		return R.drawable.ic_pencil;
	}

	@Override
	public void render() {
		resetIconCache();
		setEnabled(isSpaceKey() || toggleMode.isAvailable(tt9));
		super.render();
	}
}
