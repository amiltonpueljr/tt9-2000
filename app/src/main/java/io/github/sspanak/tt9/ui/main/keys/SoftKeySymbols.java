// Added in the TT9 2000 (https://github.com/amiltonpueljr/tt9-2000), 2026. See TT9-2000.md.
package io.github.sspanak.tt9.ui.main.keys;

import android.content.Context;
import android.util.AttributeSet;

import io.github.sspanak.tt9.R;
import io.github.sspanak.tt9.ime.modes.InputModeKind;

/**
 * "&amp;☺" key: opens the panel with special characters and emojis.
 */
public class SoftKeySymbols extends BaseSoftKeyWithIcons {
	public SoftKeySymbols(Context context) { super(context); }
	public SoftKeySymbols(Context context, AttributeSet attrs) { super(context, attrs); }
	public SoftKeySymbols(Context context, AttributeSet attrs, int defStyleAttr) { super(context, attrs, defStyleAttr); }

	@Override
	protected boolean handleRelease() {
		if (tt9 == null || tt9.getMainView() == null) {
			return false;
		}
		tt9.getMainView().showSymbols();
		return true;
	}

	@Override protected String getAccessibilityText() { return getContext().getString(R.string.symbols_key); }
	@Override protected int getCentralIcon() { return R.drawable.ic_symbols; }
	@Override protected float getCentralIconScale() { return super.getCentralIconScale() * 1.35f; }

	@Override
	public void render() {
		setEnabled(
			tt9 != null
			&& !tt9.isVoiceInputActive()
			&& !tt9.isInputTypeNumeric()
			&& !tt9.isInputTypePhone()
			&& !InputModeKind.isPassthrough(tt9.getInputMode())
		);
		super.render();
	}
}
