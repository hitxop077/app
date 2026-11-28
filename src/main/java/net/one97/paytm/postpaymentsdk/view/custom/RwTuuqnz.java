package net.one97.paytm.postpaymentsdk.view.custom;

import android.widget.ImageView;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RwTuuqnz {
    public final TextView aXYSYCVY;
    public final ImageView eszJ2B0a;

    public RwTuuqnz(ImageView imageView, TextView nameInitialsTv) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(nameInitialsTv, "nameInitialsTv");
        this.eszJ2B0a = imageView;
        this.aXYSYCVY = nameInitialsTv;
    }

    public final TextView aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RwTuuqnz)) {
            return false;
        }
        RwTuuqnz rwTuuqnz = (RwTuuqnz) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, rwTuuqnz.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, rwTuuqnz.aXYSYCVY);
    }

    public final ImageView eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "ReceiverAvatarViews(imageView=" + this.eszJ2B0a + ", nameInitialsTv=" + this.aXYSYCVY + ")";
    }
}
