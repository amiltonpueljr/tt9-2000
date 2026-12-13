// Added in the TT9 2000 (https://github.com/amiltonpueljr/tt9-2000), 2026. See TT9-2000.md.
package io.github.sspanak.tt9.ui.main.keys;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import io.github.sspanak.tt9.R;

/**
 * TT9 2000: the gear key only appears in 123 mode, between "0" and Enter. In text modes it is
 * hidden and Enter takes its place (the settings are then opened by holding "123").
 */
public class SoftKeyNumericSettings extends SoftKeySettings {
	private static final float ENTER_WEIGHT_TEXT = 112;
	private static final float ENTER_WEIGHT_NUMERIC = 65;

	public SoftKeyNumericSettings(Context context) { super(context); }
	public SoftKeyNumericSettings(Context context, AttributeSet attrs) { super(context, attrs); }
	public SoftKeyNumericSettings(Context context, AttributeSet attrs, int defStyleAttr) { super(context, attrs, defStyleAttr); }

	@Override
	public void render() {
		final boolean isVisible = tt9 != null && tt9.isInputModeNumeric();

		if (getParent() instanceof View wrapper) {
			wrapper.setVisibility(isVisible ? VISIBLE : GONE);

			if (wrapper.getParent() instanceof ViewGroup row) {
				final View enter = row.findViewById(R.id.soft_key_wrapper_8);
				if (enter != null && enter.getLayoutParams() instanceof LinearLayout.LayoutParams params) {
					final float weight = isVisible ? ENTER_WEIGHT_NUMERIC : ENTER_WEIGHT_TEXT;
					if (params.weight != weight) {
						params.weight = weight;
						enter.setLayoutParams(params);
					}
				}
			}
		}

		super.render();
	}
}
