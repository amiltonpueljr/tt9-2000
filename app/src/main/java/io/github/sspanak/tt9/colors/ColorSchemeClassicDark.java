// Added in the TT9 2000 (https://github.com/amiltonpueljr/tt9-2000), 2026. See TT9-2000.md.
package io.github.sspanak.tt9.colors;

import android.content.Context;
import android.graphics.Color;

import androidx.annotation.NonNull;

import io.github.sspanak.tt9.R;

public class ColorSchemeClassicDark extends AbstractColorScheme {
	public static final int ID = -10;

	public ColorSchemeClassicDark(@NonNull Context context) {
		super(context, R.style.TTheme_ClassicDark, true);
	}

	@Override
	public int getId() {
		return ID;
	}

	@Override
	public int getTopBarBackground() {
		return keyFnBackground;
	}

	@Override
	public int getNavigationBarBackground() {
		return Color.BLACK;
	}

	@Override
	public int getName() {
		return R.string.pref_color_scheme_classic_dark;
	}
}
