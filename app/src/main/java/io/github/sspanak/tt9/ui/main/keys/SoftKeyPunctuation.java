// Added in the TT9 2000 (https://github.com/amiltonpueljr/tt9-2000), 2026. See TT9-2000.md.
package io.github.sspanak.tt9.ui.main.keys;

import android.content.Context;
import android.util.AttributeSet;

import io.github.sspanak.tt9.R;

/**
 * Side key that types a single fixed character, taken from android:tag
 * (for example ".", "?" or "!"). In 123 mode the keys change: "." becomes "+",
 * "?" becomes "." and "!" becomes ",".
 */
public class SoftKeyPunctuation extends SoftKeyText {
	public SoftKeyPunctuation(Context context) { super(context); }
	public SoftKeyPunctuation(Context context, AttributeSet attrs) { super(context, attrs); }
	public SoftKeyPunctuation(Context context, AttributeSet attrs, int defStyleAttr) { super(context, attrs, defStyleAttr); }

	@Override
	protected String getKeyChar() {
		if (tt9 != null && tt9.isInputModeNumeric()) {
			final int id = getId();
			if (id == R.id.soft_key_side_period) return "+";
			if (id == R.id.soft_key_side_question) return ".";
			if (id == R.id.soft_key_side_exclamation) return ",";
		}

		final Object tag = getTag();
		return tag != null ? tag.toString() : "";
	}

	@Override
	protected boolean shouldHide() {
		return false;
	}
}
