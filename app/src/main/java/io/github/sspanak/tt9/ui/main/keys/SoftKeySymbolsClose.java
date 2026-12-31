// Added in the TT9 2000 (https://github.com/amiltonpueljr/tt9-2000), 2026. See TT9-2000.md.
package io.github.sspanak.tt9.ui.main.keys;

import android.content.Context;
import android.util.AttributeSet;

/**
 * "Abc" key: closes the symbols panel and goes back to the letters.
 */
public class SoftKeySymbolsClose extends SoftKey {
	public SoftKeySymbolsClose(Context context) { super(context); }
	public SoftKeySymbolsClose(Context context, AttributeSet attrs) { super(context, attrs); }
	public SoftKeySymbolsClose(Context context, AttributeSet attrs, int defStyleAttr) { super(context, attrs, defStyleAttr); }

	@Override
	protected boolean handleRelease() {
		if (tt9 == null || tt9.getMainView() == null) {
			return false;
		}
		tt9.getMainView().showKeyboard();
		return true;
	}

	@Override protected String getTitle() { return "Abc"; }
}
