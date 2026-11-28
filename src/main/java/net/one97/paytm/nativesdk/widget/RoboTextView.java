package net.one97.paytm.nativesdk.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.DeviceInfoUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class RoboTextView extends AppCompatTextView {
    public RoboTextView(Context context) {
        super(context);
    }

    private void setAttribute(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RoboTextView);
        try {
            int integer = typedArrayObtainStyledAttributes.getInteger(R.styleable.RoboTextView_fontType, 0);
            typedArrayObtainStyledAttributes.recycle();
            if (integer != 0) {
                if (integer == 1) {
                    if (DeviceInfoUtils.getOSVersion() >= 14) {
                        setTypeface(Typeface.create("sans-serif-light", 0));
                        return;
                    } else {
                        setTypeface(null, 0);
                        return;
                    }
                }
                if (integer == 2) {
                    if (DeviceInfoUtils.getOSVersion() >= 14) {
                        setTypeface(Typeface.create("sans-serif", 0));
                        return;
                    } else {
                        setTypeface(null, 0);
                        return;
                    }
                }
                if (integer == 3) {
                    if (DeviceInfoUtils.getOSVersion() >= 14) {
                        setTypeface(Typeface.create("sans-serif-medium", 0));
                        return;
                    } else {
                        setTypeface(null, 1);
                        return;
                    }
                }
                if (integer == 4) {
                    if (DeviceInfoUtils.getOSVersion() >= 14) {
                        setTypeface(Typeface.create("sans-serif", 1));
                        return;
                    } else {
                        setTypeface(null, 1);
                        return;
                    }
                }
                if (integer != 5) {
                    return;
                }
                if (DeviceInfoUtils.getOSVersion() >= 14) {
                    setTypeface(Typeface.create("sans-serif", 2));
                } else {
                    setTypeface(null, 2);
                }
            }
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public RoboTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (isInEditMode()) {
            return;
        }
        setAttribute(context, attributeSet);
    }

    public RoboTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        if (isInEditMode()) {
            return;
        }
        setAttribute(context, attributeSet);
    }
}
