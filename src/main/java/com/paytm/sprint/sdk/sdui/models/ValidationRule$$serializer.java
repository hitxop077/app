package com.paytm.sprint.sdk.sdui.models;

import Ab.XbU7b;
import Bb.LNd998w;
import Bb.N1vNRFSd;
import Bb.RFQ3AA8;
import Cb.FjjWA4N;
import Cb.GMtmhHQ;
import Cb.GU39Hcg;
import Cb.HUwff;
import Cb.KpPYc30;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p739yb.AAnYcst;
import p739yb.AXWzg4r;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/paytm/sprint/sdk/sdui/models/ValidationRule.$serializer", "LCb/GMtmhHQ;", "Lcom/paytm/sprint/sdk/sdui/models/ValidationRule;", "<init>", "()V", "LBb/XbU7b;", "encoder", "value", "", "serialize", "(LBb/XbU7b;Lcom/paytm/sprint/sdk/sdui/models/ValidationRule;)V", "LBb/N1vNRFSd;", "decoder", "deserialize", "(LBb/N1vNRFSd;)Lcom/paytm/sprint/sdk/sdui/models/ValidationRule;", "", "Lyb/AAnYcst;", "childSerializers", "()[Lyb/AAnYcst;", "LAb/XbU7b;", "descriptor", "LAb/XbU7b;", "getDescriptor", "()LAb/XbU7b;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public /* synthetic */ class ValidationRule$$serializer implements GMtmhHQ {
    public static final int $stable;
    public static final ValidationRule$$serializer INSTANCE;
    private static final XbU7b descriptor;

    static {
        ValidationRule$$serializer validationRule$$serializer = new ValidationRule$$serializer();
        INSTANCE = validationRule$$serializer;
        $stable = 8;
        KpPYc30 kpPYc30 = new KpPYc30("com.paytm.sprint.sdk.sdui.models.ValidationRule", validationRule$$serializer, 5);
        kpPYc30.uYRSwDm("field", false);
        kpPYc30.uYRSwDm("regex", false);
        kpPYc30.uYRSwDm("errorMessage", false);
        kpPYc30.uYRSwDm("validateOnInput", true);
        kpPYc30.uYRSwDm("validateOnClick", true);
        descriptor = kpPYc30;
    }

    private ValidationRule$$serializer() {
    }

    @Override // Cb.GMtmhHQ
    public final AAnYcst[] childSerializers() {
        HUwff hUwff = HUwff.eszJ2B0a;
        GU39Hcg gU39Hcg = GU39Hcg.eszJ2B0a;
        return new AAnYcst[]{hUwff, hUwff, hUwff, gU39Hcg, gU39Hcg};
    }

    @Override // p739yb.MY3jR
    public final ValidationRule deserialize(N1vNRFSd decoder) {
        String strDUI84;
        boolean zJdF33N;
        boolean zJdF33N2;
        String str;
        String str2;
        int i10;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        XbU7b xbU7b = descriptor;
        RFQ3AA8 rfq3aa8ELbhX59K = decoder.eLbhX59K(xbU7b);
        if (rfq3aa8ELbhX59K.rjljd6i()) {
            strDUI84 = rfq3aa8ELbhX59K.dUI84(xbU7b, 0);
            String strDUI85 = rfq3aa8ELbhX59K.dUI84(xbU7b, 1);
            String strDUI86 = rfq3aa8ELbhX59K.dUI84(xbU7b, 2);
            zJdF33N = rfq3aa8ELbhX59K.jdF33N(xbU7b, 3);
            zJdF33N2 = rfq3aa8ELbhX59K.jdF33N(xbU7b, 4);
            str = strDUI86;
            str2 = strDUI85;
            i10 = 31;
        } else {
            strDUI84 = null;
            String strDUI87 = null;
            String strDUI88 = null;
            boolean z10 = true;
            boolean zJdF33N3 = false;
            boolean zJdF33N4 = false;
            int i11 = 0;
            while (z10) {
                int iC1pvtY = rfq3aa8ELbhX59K.c1pvtY(xbU7b);
                if (iC1pvtY == -1) {
                    z10 = false;
                } else if (iC1pvtY == 0) {
                    strDUI84 = rfq3aa8ELbhX59K.dUI84(xbU7b, 0);
                    i11 |= 1;
                } else if (iC1pvtY == 1) {
                    strDUI88 = rfq3aa8ELbhX59K.dUI84(xbU7b, 1);
                    i11 |= 2;
                } else if (iC1pvtY == 2) {
                    strDUI87 = rfq3aa8ELbhX59K.dUI84(xbU7b, 2);
                    i11 |= 4;
                } else if (iC1pvtY == 3) {
                    zJdF33N3 = rfq3aa8ELbhX59K.jdF33N(xbU7b, 3);
                    i11 |= 8;
                } else {
                    if (iC1pvtY != 4) {
                        throw new AXWzg4r(iC1pvtY);
                    }
                    zJdF33N4 = rfq3aa8ELbhX59K.jdF33N(xbU7b, 4);
                    i11 |= 16;
                }
            }
            zJdF33N = zJdF33N3;
            zJdF33N2 = zJdF33N4;
            str = strDUI87;
            str2 = strDUI88;
            i10 = i11;
        }
        String str3 = strDUI84;
        rfq3aa8ELbhX59K.aXYSYCVY(xbU7b);
        return new ValidationRule(i10, str3, str2, str, zJdF33N, zJdF33N2, (FjjWA4N) null);
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public final XbU7b getDescriptor() {
        return descriptor;
    }

    @Override // p739yb.VI3TfJlk
    public final void serialize(Bb.XbU7b encoder, ValidationRule value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        XbU7b xbU7b = descriptor;
        LNd998w lNd998wELbhX59K = encoder.eLbhX59K(xbU7b);
        ValidationRule.write$Self$sprint_sdk_release(value, lNd998wELbhX59K, xbU7b);
        lNd998wELbhX59K.aXYSYCVY(xbU7b);
    }

    @Override // Cb.GMtmhHQ
    public /* bridge */ /* synthetic */ AAnYcst[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
