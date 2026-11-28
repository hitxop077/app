package com.paytm.sprint.sdk.sdui.actions;

import Cb.FjjWA4N;
import Cb.HUwff;
import Cb.KpPYc30;
import Cb.RNKsLmd;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/paytm/sprint/sdk/sdui/actions/Action.ScrollTo.$serializer", "LCb/GMtmhHQ;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$ScrollTo;", "<init>", "()V", "LBb/XbU7b;", "encoder", "value", "", "serialize", "(LBb/XbU7b;Lcom/paytm/sprint/sdk/sdui/actions/Action$ScrollTo;)V", "LBb/N1vNRFSd;", "decoder", "deserialize", "(LBb/N1vNRFSd;)Lcom/paytm/sprint/sdk/sdui/actions/Action$ScrollTo;", "", "Lyb/AAnYcst;", "childSerializers", "()[Lyb/AAnYcst;", "LAb/XbU7b;", "descriptor", "LAb/XbU7b;", "getDescriptor", "()LAb/XbU7b;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public /* synthetic */ class Action$ScrollTo$$serializer implements Cb.GMtmhHQ {
    public static final int $stable;
    public static final Action$ScrollTo$$serializer INSTANCE;
    private static final Ab.XbU7b descriptor;

    static {
        Action$ScrollTo$$serializer action$ScrollTo$$serializer = new Action$ScrollTo$$serializer();
        INSTANCE = action$ScrollTo$$serializer;
        $stable = 8;
        KpPYc30 kpPYc30 = new KpPYc30("scrollTo", action$ScrollTo$$serializer, 8);
        kpPYc30.uYRSwDm("target", false);
        kpPYc30.uYRSwDm("direction", true);
        kpPYc30.uYRSwDm("index", true);
        kpPYc30.uYRSwDm("offset", true);
        kpPYc30.uYRSwDm("dx", true);
        kpPYc30.uYRSwDm("dy", true);
        kpPYc30.uYRSwDm("animate", true);
        kpPYc30.uYRSwDm("condition", true);
        descriptor = kpPYc30;
    }

    private Action$ScrollTo$$serializer() {
    }

    @Override // Cb.GMtmhHQ
    public final p739yb.AAnYcst[] childSerializers() {
        HUwff hUwff = HUwff.eszJ2B0a;
        p739yb.AAnYcst aAnYcstMTWLV = p768zb.MY3jR.mTWLV(hUwff);
        p739yb.AAnYcst aAnYcstMTWLV2 = p768zb.MY3jR.mTWLV(RNKsLmd.eszJ2B0a);
        Cb.ItX6BnZf itX6BnZf = Cb.ItX6BnZf.eszJ2B0a;
        return new p739yb.AAnYcst[]{hUwff, aAnYcstMTWLV, aAnYcstMTWLV2, p768zb.MY3jR.mTWLV(itX6BnZf), p768zb.MY3jR.mTWLV(itX6BnZf), p768zb.MY3jR.mTWLV(itX6BnZf), Cb.GU39Hcg.eszJ2B0a, p768zb.MY3jR.mTWLV(hUwff)};
    }

    @Override // p739yb.MY3jR
    public final Action.ScrollTo deserialize(Bb.N1vNRFSd decoder) {
        boolean z10;
        String str;
        Float f10;
        Float f11;
        int i10;
        String str2;
        String str3;
        Integer num;
        Float f12;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Ab.XbU7b xbU7b = descriptor;
        Bb.RFQ3AA8 rfq3aa8ELbhX59K = decoder.eLbhX59K(xbU7b);
        int i11 = 7;
        if (rfq3aa8ELbhX59K.rjljd6i()) {
            String strDUI84 = rfq3aa8ELbhX59K.dUI84(xbU7b, 0);
            HUwff hUwff = HUwff.eszJ2B0a;
            String str4 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 1, hUwff, null);
            Integer num2 = (Integer) rfq3aa8ELbhX59K.fk0tr(xbU7b, 2, RNKsLmd.eszJ2B0a, null);
            Cb.ItX6BnZf itX6BnZf = Cb.ItX6BnZf.eszJ2B0a;
            Float f13 = (Float) rfq3aa8ELbhX59K.fk0tr(xbU7b, 3, itX6BnZf, null);
            Float f14 = (Float) rfq3aa8ELbhX59K.fk0tr(xbU7b, 4, itX6BnZf, null);
            Float f15 = (Float) rfq3aa8ELbhX59K.fk0tr(xbU7b, 5, itX6BnZf, null);
            boolean zJdF33N = rfq3aa8ELbhX59K.jdF33N(xbU7b, 6);
            str2 = strDUI84;
            str = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 7, hUwff, null);
            z10 = zJdF33N;
            f10 = f15;
            f12 = f13;
            f11 = f14;
            num = num2;
            str3 = str4;
            i10 = 255;
        } else {
            boolean z11 = true;
            boolean zJdF33N2 = false;
            String str5 = null;
            Float f16 = null;
            String strDUI85 = null;
            String str6 = null;
            Integer num3 = null;
            Float f17 = null;
            int i12 = 0;
            Float f18 = null;
            while (z11) {
                int iC1pvtY = rfq3aa8ELbhX59K.c1pvtY(xbU7b);
                switch (iC1pvtY) {
                    case -1:
                        z11 = false;
                        break;
                    case 0:
                        strDUI85 = rfq3aa8ELbhX59K.dUI84(xbU7b, 0);
                        i12 |= 1;
                        i11 = 7;
                        break;
                    case 1:
                        str6 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 1, HUwff.eszJ2B0a, str6);
                        i12 |= 2;
                        i11 = 7;
                        break;
                    case 2:
                        num3 = (Integer) rfq3aa8ELbhX59K.fk0tr(xbU7b, 2, RNKsLmd.eszJ2B0a, num3);
                        i12 |= 4;
                        i11 = 7;
                        break;
                    case 3:
                        f17 = (Float) rfq3aa8ELbhX59K.fk0tr(xbU7b, 3, Cb.ItX6BnZf.eszJ2B0a, f17);
                        i12 |= 8;
                        i11 = 7;
                        break;
                    case 4:
                        f18 = (Float) rfq3aa8ELbhX59K.fk0tr(xbU7b, 4, Cb.ItX6BnZf.eszJ2B0a, f18);
                        i12 |= 16;
                        break;
                    case 5:
                        f16 = (Float) rfq3aa8ELbhX59K.fk0tr(xbU7b, 5, Cb.ItX6BnZf.eszJ2B0a, f16);
                        i12 |= 32;
                        break;
                    case 6:
                        zJdF33N2 = rfq3aa8ELbhX59K.jdF33N(xbU7b, 6);
                        i12 |= 64;
                        break;
                    case 7:
                        str5 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, i11, HUwff.eszJ2B0a, str5);
                        i12 |= 128;
                        break;
                    default:
                        throw new p739yb.AXWzg4r(iC1pvtY);
                }
            }
            z10 = zJdF33N2;
            str = str5;
            f10 = f16;
            f11 = f18;
            i10 = i12;
            str2 = strDUI85;
            str3 = str6;
            num = num3;
            f12 = f17;
        }
        rfq3aa8ELbhX59K.aXYSYCVY(xbU7b);
        return new Action.ScrollTo(i10, str2, str3, num, f12, f11, f10, z10, str, (FjjWA4N) null);
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public final Ab.XbU7b getDescriptor() {
        return descriptor;
    }

    @Override // p739yb.VI3TfJlk
    public final void serialize(Bb.XbU7b encoder, Action.ScrollTo value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        Ab.XbU7b xbU7b = descriptor;
        Bb.LNd998w lNd998wELbhX59K = encoder.eLbhX59K(xbU7b);
        Action.ScrollTo.write$Self$sprint_sdk_release(value, lNd998wELbhX59K, xbU7b);
        lNd998wELbhX59K.aXYSYCVY(xbU7b);
    }

    @Override // Cb.GMtmhHQ
    public /* bridge */ /* synthetic */ p739yb.AAnYcst[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
