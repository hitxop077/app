package p563se;

import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class NUIvmoc implements AXWzg4r.MY3jR {
    public final void aXYSYCVY(View view, String str) {
        ((TextView) view).setHint(str);
    }

    public final void eLbhX59K(View view, String str) {
        ((TextView) view).setText(str);
    }

    @Override // se.AXWzg4r.MY3jR
    public View eszJ2B0a(View view, AttributeSet attributeSet) {
        if (view != null && getViewType().isInstance(view)) {
            Resources resources = view.getContext().getResources();
            for (int i10 = 0; i10 < attributeSet.getAttributeCount(); i10++) {
                String attributeName = attributeSet.getAttributeName(i10);
                attributeName.getClass();
                switch (attributeName) {
                    case "android:hint":
                    case "hint":
                        String attributeValue = attributeSet.getAttributeValue(i10);
                        if (attributeValue == null || !attributeValue.startsWith("@")) {
                            break;
                        } else {
                            aXYSYCVY(view, resources.getString(attributeSet.getAttributeResourceValue(i10, 0)));
                            break;
                        }
                        break;
                    case "android:text":
                    case "text":
                        String attributeValue2 = attributeSet.getAttributeValue(i10);
                        if (attributeValue2 == null || !attributeValue2.startsWith("@")) {
                            break;
                        } else {
                            eLbhX59K(view, resources.getString(attributeSet.getAttributeResourceValue(i10, 0)));
                            break;
                        }
                        break;
                }
            }
        }
        return view;
    }

    @Override // se.AXWzg4r.MY3jR
    public Class getViewType() {
        return TextView.class;
    }
}
