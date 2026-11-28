package com.paytm.sprint.sdk.sdui.actions;

import Cb.FjjWA4N;
import Cb.HUwff;
import Cb.KpPYc30;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/paytm/sprint/sdk/sdui/actions/Action.CopyToClipboard.$serializer", "LCb/GMtmhHQ;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$CopyToClipboard;", "<init>", "()V", "LBb/XbU7b;", "encoder", "value", "", "serialize", "(LBb/XbU7b;Lcom/paytm/sprint/sdk/sdui/actions/Action$CopyToClipboard;)V", "LBb/N1vNRFSd;", "decoder", "deserialize", "(LBb/N1vNRFSd;)Lcom/paytm/sprint/sdk/sdui/actions/Action$CopyToClipboard;", "", "Lyb/AAnYcst;", "childSerializers", "()[Lyb/AAnYcst;", "LAb/XbU7b;", "descriptor", "LAb/XbU7b;", "getDescriptor", "()LAb/XbU7b;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public /* synthetic */ class Action$CopyToClipboard$$serializer implements Cb.GMtmhHQ {
    public static final int $stable;
    public static final Action$CopyToClipboard$$serializer INSTANCE;
    private static final Ab.XbU7b descriptor;

    static {
        Action$CopyToClipboard$$serializer action$CopyToClipboard$$serializer = new Action$CopyToClipboard$$serializer();
        INSTANCE = action$CopyToClipboard$$serializer;
        $stable = 8;
        KpPYc30 kpPYc30 = new KpPYc30("copyToClipboard", action$CopyToClipboard$$serializer, 4);
        kpPYc30.uYRSwDm("value", false);
        kpPYc30.uYRSwDm("showToast", true);
        kpPYc30.uYRSwDm("toastMessage", true);
        kpPYc30.uYRSwDm("condition", true);
        descriptor = kpPYc30;
    }

    private Action$CopyToClipboard$$serializer() {
    }

    @Override // Cb.GMtmhHQ
    public final p739yb.AAnYcst[] childSerializers() {
        HUwff hUwff = HUwff.eszJ2B0a;
        return new p739yb.AAnYcst[]{hUwff, Cb.GU39Hcg.eszJ2B0a, hUwff, p768zb.MY3jR.mTWLV(hUwff)};
    }

    @Override // p739yb.MY3jR
    public final Action.CopyToClipboard deserialize(Bb.N1vNRFSd decoder) {
        boolean z10;
        int i10;
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Ab.XbU7b xbU7b = descriptor;
        Bb.RFQ3AA8 rfq3aa8ELbhX59K = decoder.eLbhX59K(xbU7b);
        if (rfq3aa8ELbhX59K.rjljd6i()) {
            String strDUI84 = rfq3aa8ELbhX59K.dUI84(xbU7b, 0);
            boolean zJdF33N = rfq3aa8ELbhX59K.jdF33N(xbU7b, 1);
            String strDUI85 = rfq3aa8ELbhX59K.dUI84(xbU7b, 2);
            str = strDUI84;
            str3 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 3, HUwff.eszJ2B0a, null);
            str2 = strDUI85;
            z10 = zJdF33N;
            i10 = 15;
        } else {
            boolean z11 = true;
            boolean zJdF33N2 = false;
            String strDUI86 = null;
            String strDUI87 = null;
            String str4 = null;
            int i11 = 0;
            while (z11) {
                int iC1pvtY = rfq3aa8ELbhX59K.c1pvtY(xbU7b);
                if (iC1pvtY == -1) {
                    z11 = false;
                } else if (iC1pvtY == 0) {
                    strDUI86 = rfq3aa8ELbhX59K.dUI84(xbU7b, 0);
                    i11 |= 1;
                } else if (iC1pvtY == 1) {
                    zJdF33N2 = rfq3aa8ELbhX59K.jdF33N(xbU7b, 1);
                    i11 |= 2;
                } else if (iC1pvtY == 2) {
                    strDUI87 = rfq3aa8ELbhX59K.dUI84(xbU7b, 2);
                    i11 |= 4;
                } else {
                    if (iC1pvtY != 3) {
                        throw new p739yb.AXWzg4r(iC1pvtY);
                    }
                    str4 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 3, HUwff.eszJ2B0a, str4);
                    i11 |= 8;
                }
            }
            z10 = zJdF33N2;
            i10 = i11;
            str = strDUI86;
            str2 = strDUI87;
            str3 = str4;
        }
        rfq3aa8ELbhX59K.aXYSYCVY(xbU7b);
        return new Action.CopyToClipboard(i10, str, z10, str2, str3, (FjjWA4N) null);
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public final Ab.XbU7b getDescriptor() {
        return descriptor;
    }

    @Override // p739yb.VI3TfJlk
    public final void serialize(Bb.XbU7b encoder, Action.CopyToClipboard value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        Ab.XbU7b xbU7b = descriptor;
        Bb.LNd998w lNd998wELbhX59K = encoder.eLbhX59K(xbU7b);
        Action.CopyToClipboard.write$Self$sprint_sdk_release(value, lNd998wELbhX59K, xbU7b);
        lNd998wELbhX59K.aXYSYCVY(xbU7b);
    }

    @Override // Cb.GMtmhHQ
    public /* bridge */ /* synthetic */ p739yb.AAnYcst[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
