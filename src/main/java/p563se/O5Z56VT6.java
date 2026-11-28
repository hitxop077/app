package p563se;

import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Toolbar;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class O5Z56VT6 implements AXWzg4r.MY3jR {
    private void aXYSYCVY(View view, String str) {
        ((Toolbar) view).setTitle(str);
    }

    @Override // se.AXWzg4r.MY3jR
    public View eszJ2B0a(View view, AttributeSet attributeSet) {
        String attributeValue;
        if (view != null && getViewType().isInstance(view)) {
            Resources resources = view.getContext().getResources();
            for (int i10 = 0; i10 < attributeSet.getAttributeCount(); i10++) {
                String attributeName = attributeSet.getAttributeName(i10);
                attributeName.getClass();
                if ((attributeName.equals("android:title") || attributeName.equals("title")) && (attributeValue = attributeSet.getAttributeValue(i10)) != null && attributeValue.startsWith("@")) {
                    aXYSYCVY(view, resources.getString(attributeSet.getAttributeResourceValue(i10, 0)));
                }
            }
        }
        return view;
    }

    @Override // se.AXWzg4r.MY3jR
    public Class getViewType() {
        return Toolbar.class;
    }
}
