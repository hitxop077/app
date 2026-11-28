package androidx.compose.ui.text.font;

import android.content.Context;
import android.graphics.Typeface;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR implements U080F {
    public final InterfaceC0543MY3jR aXYSYCVY;
    public final GMtmhHQ eLbhX59K;
    public final int eszJ2B0a;

    /* JADX INFO: renamed from: androidx.compose.ui.text.font.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC0543MY3jR {
        Object aXYSYCVY(Context context, MY3jR mY3jR, Continuation continuation);

        Typeface eszJ2B0a(Context context, MY3jR mY3jR);
    }

    public /* synthetic */ MY3jR(int i10, InterfaceC0543MY3jR interfaceC0543MY3jR, GMtmhHQ gMtmhHQ, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, interfaceC0543MY3jR, gMtmhHQ);
    }

    @Override // androidx.compose.ui.text.font.U080F
    public final int eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public final GMtmhHQ ivfTYNl() {
        return this.eLbhX59K;
    }

    public final InterfaceC0543MY3jR zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public MY3jR(int i10, InterfaceC0543MY3jR interfaceC0543MY3jR, GMtmhHQ gMtmhHQ) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = interfaceC0543MY3jR;
        this.eLbhX59K = gMtmhHQ;
    }
}
