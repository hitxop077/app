package net.one97.storefront.customviews;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import net.one97.storefront.R;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.utils.LogUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class SFRobotoTextView extends AppCompatTextView {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class FontType {
        public static final int ROBOTOBOLD = 4;
        public static final int ROBOTOITALIC = 5;
        public static final int ROBOTOLIGHT = 1;
        public static final int ROBOTOMEDIUM = 3;
        public static final int ROBOTOREGULAR = 2;

        private FontType() {
        }
    }

    public SFRobotoTextView(Context context) {
        super(context);
        if (isInEditMode()) {
            return;
        }
        init();
    }

    private void init() {
        if (isInEditMode()) {
            return;
        }
        try {
            if (getTypeface() != null && (getTypeface() == null || getTypeface().equals(Typefaces.get(getContext(), "Roboto-Light.ttf")))) {
                return;
            }
            setTypeface(Typefaces.get(getContext(), "Roboto-Light.ttf"));
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    private void setAttribute(Context context, AttributeSet attributeSet) {
        ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.SFRobotoTextView);
        try {
            int integer = typedArrayObtainStyledAttributes.getInteger(R.styleable.SFRobotoTextView_sfFontType, 0);
            typedArrayObtainStyledAttributes.recycle();
            if (integer != 0) {
                setFont(communicationListener, integer);
            }
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    private void setFont(ISFCommunicationListener iSFCommunicationListener, int i10) {
        if (i10 == 1) {
            if (iSFCommunicationListener == null || iSFCommunicationListener.getOSVersion() < 14) {
                setTypeface(null, 0);
                return;
            } else {
                setTypeface(Typeface.create("sans-serif-light", 0));
                return;
            }
        }
        if (i10 == 2) {
            if (iSFCommunicationListener == null || iSFCommunicationListener.getOSVersion() < 14) {
                setTypeface(null, 0);
                return;
            } else {
                setTypeface(Typeface.create("sans-serif", 0));
                return;
            }
        }
        if (i10 == 3) {
            if (iSFCommunicationListener == null || iSFCommunicationListener.getOSVersion() < 14) {
                setTypeface(null, 1);
                return;
            } else {
                setTypeface(Typeface.create("sans-serif-medium", 0));
                return;
            }
        }
        if (i10 == 4) {
            if (iSFCommunicationListener == null || iSFCommunicationListener.getOSVersion() < 14) {
                setTypeface(null, 1);
                return;
            } else {
                setTypeface(Typeface.create("sans-serif", 1));
                return;
            }
        }
        if (i10 != 5) {
            setTypeface(null, 0);
        } else if (iSFCommunicationListener == null || iSFCommunicationListener.getOSVersion() < 14) {
            setTypeface(null, 2);
        } else {
            setTypeface(Typeface.create("sans-serif", 2));
        }
    }

    public void setFontType(int i10) {
        if (i10 != 0) {
            setFont(SFArtifact.getInstance().getCommunicationListener(), i10);
        }
        invalidate();
    }

    public SFRobotoTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (isInEditMode()) {
            return;
        }
        setAttribute(context, attributeSet);
    }

    public SFRobotoTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        if (isInEditMode()) {
            return;
        }
        setAttribute(context, attributeSet);
    }
}
