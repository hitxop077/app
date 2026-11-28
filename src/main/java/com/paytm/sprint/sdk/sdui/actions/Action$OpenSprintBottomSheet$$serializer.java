package com.paytm.sprint.sdk.sdui.actions;

import Cb.FjjWA4N;
import Cb.HUwff;
import Cb.KpPYc30;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/paytm/sprint/sdk/sdui/actions/Action.OpenSprintBottomSheet.$serializer", "LCb/GMtmhHQ;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintBottomSheet;", "<init>", "()V", "LBb/XbU7b;", "encoder", "value", "", "serialize", "(LBb/XbU7b;Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintBottomSheet;)V", "LBb/N1vNRFSd;", "decoder", "deserialize", "(LBb/N1vNRFSd;)Lcom/paytm/sprint/sdk/sdui/actions/Action$OpenSprintBottomSheet;", "", "Lyb/AAnYcst;", "childSerializers", "()[Lyb/AAnYcst;", "LAb/XbU7b;", "descriptor", "LAb/XbU7b;", "getDescriptor", "()LAb/XbU7b;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public /* synthetic */ class Action$OpenSprintBottomSheet$$serializer implements Cb.GMtmhHQ {
    public static final int $stable;
    public static final Action$OpenSprintBottomSheet$$serializer INSTANCE;
    private static final Ab.XbU7b descriptor;

    static {
        Action$OpenSprintBottomSheet$$serializer action$OpenSprintBottomSheet$$serializer = new Action$OpenSprintBottomSheet$$serializer();
        INSTANCE = action$OpenSprintBottomSheet$$serializer;
        $stable = 8;
        KpPYc30 kpPYc30 = new KpPYc30("openSprintBottomSheet", action$OpenSprintBottomSheet$$serializer, 10);
        kpPYc30.uYRSwDm("layoutUrl", false);
        kpPYc30.uYRSwDm("dataUrl", false);
        kpPYc30.uYRSwDm("layoutUrlTag", true);
        kpPYc30.uYRSwDm("dataUrlTag", true);
        kpPYc30.uYRSwDm(p497q7.SFMiYa.EXTRA_LAYOUT_TYPE, true);
        kpPYc30.uYRSwDm("dataType", true);
        kpPYc30.uYRSwDm("title", true);
        kpPYc30.uYRSwDm("params", true);
        kpPYc30.uYRSwDm("resultKey", true);
        kpPYc30.uYRSwDm("condition", true);
        descriptor = kpPYc30;
    }

    private Action$OpenSprintBottomSheet$$serializer() {
    }

    @Override // Cb.GMtmhHQ
    public final p739yb.AAnYcst[] childSerializers() {
        p739yb.AAnYcst[] aAnYcstArr = Action.OpenSprintBottomSheet.$childSerializers;
        HUwff hUwff = HUwff.eszJ2B0a;
        return new p739yb.AAnYcst[]{hUwff, hUwff, p768zb.MY3jR.mTWLV(hUwff), p768zb.MY3jR.mTWLV(hUwff), p768zb.MY3jR.mTWLV(hUwff), p768zb.MY3jR.mTWLV(hUwff), p768zb.MY3jR.mTWLV(hUwff), aAnYcstArr[7], hUwff, p768zb.MY3jR.mTWLV(hUwff)};
    }

    @Override // p739yb.MY3jR
    public final Action.OpenSprintBottomSheet deserialize(Bb.N1vNRFSd decoder) {
        int i10;
        String str;
        Map map;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Ab.XbU7b xbU7b = descriptor;
        Bb.RFQ3AA8 rfq3aa8ELbhX59K = decoder.eLbhX59K(xbU7b);
        p739yb.AAnYcst[] aAnYcstArr = Action.OpenSprintBottomSheet.$childSerializers;
        int i11 = 9;
        int i12 = 7;
        String strDUI84 = null;
        if (rfq3aa8ELbhX59K.rjljd6i()) {
            String strDUI85 = rfq3aa8ELbhX59K.dUI84(xbU7b, 0);
            String strDUI86 = rfq3aa8ELbhX59K.dUI84(xbU7b, 1);
            HUwff hUwff = HUwff.eszJ2B0a;
            String str10 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 2, hUwff, null);
            String str11 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 3, hUwff, null);
            String str12 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 4, hUwff, null);
            String str13 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 5, hUwff, null);
            String str14 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 6, hUwff, null);
            Map map2 = (Map) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, 7, aAnYcstArr[7], null);
            String strDUI87 = rfq3aa8ELbhX59K.dUI84(xbU7b, 8);
            map = map2;
            str7 = strDUI85;
            str = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 9, hUwff, null);
            str3 = str14;
            str2 = str13;
            str5 = str11;
            str9 = strDUI87;
            str4 = str12;
            str6 = str10;
            i10 = 1023;
            str8 = strDUI86;
        } else {
            boolean z10 = true;
            int i13 = 0;
            String str15 = null;
            Map map3 = null;
            String str16 = null;
            String str17 = null;
            String str18 = null;
            String str19 = null;
            String str20 = null;
            String strDUI88 = null;
            String strDUI89 = null;
            while (z10) {
                int i14 = i12;
                int iC1pvtY = rfq3aa8ELbhX59K.c1pvtY(xbU7b);
                switch (iC1pvtY) {
                    case -1:
                        z10 = false;
                        i12 = 7;
                        break;
                    case 0:
                        i13 |= 1;
                        strDUI84 = rfq3aa8ELbhX59K.dUI84(xbU7b, 0);
                        i11 = 9;
                        i12 = 7;
                        break;
                    case 1:
                        strDUI88 = rfq3aa8ELbhX59K.dUI84(xbU7b, 1);
                        i13 |= 2;
                        i11 = 9;
                        i12 = 7;
                        break;
                    case 2:
                        str20 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 2, HUwff.eszJ2B0a, str20);
                        i13 |= 4;
                        i11 = 9;
                        i12 = 7;
                        break;
                    case 3:
                        str19 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 3, HUwff.eszJ2B0a, str19);
                        i13 |= 8;
                        i11 = 9;
                        i12 = 7;
                        break;
                    case 4:
                        str18 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 4, HUwff.eszJ2B0a, str18);
                        i13 |= 16;
                        i11 = 9;
                        i12 = 7;
                        break;
                    case 5:
                        str16 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 5, HUwff.eszJ2B0a, str16);
                        i13 |= 32;
                        i11 = 9;
                        i12 = 7;
                        break;
                    case 6:
                        str17 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 6, HUwff.eszJ2B0a, str17);
                        i13 |= 64;
                        i11 = 9;
                        i12 = 7;
                        break;
                    case 7:
                        map3 = (Map) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, i14, aAnYcstArr[i14], map3);
                        i13 |= 128;
                        i12 = i14;
                        i11 = 9;
                        break;
                    case 8:
                        strDUI89 = rfq3aa8ELbhX59K.dUI84(xbU7b, 8);
                        i13 |= 256;
                        i12 = i14;
                        break;
                    case 9:
                        str15 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, i11, HUwff.eszJ2B0a, str15);
                        i13 |= ConstantsKt.MINIMUM_BLOCK_SIZE;
                        i12 = i14;
                        break;
                    default:
                        throw new p739yb.AXWzg4r(iC1pvtY);
                }
            }
            i10 = i13;
            str = str15;
            map = map3;
            str2 = str16;
            str3 = str17;
            str4 = str18;
            str5 = str19;
            str6 = str20;
            str7 = strDUI84;
            str8 = strDUI88;
            str9 = strDUI89;
        }
        rfq3aa8ELbhX59K.aXYSYCVY(xbU7b);
        return new Action.OpenSprintBottomSheet(i10, str7, str8, str6, str5, str4, str2, str3, map, str9, str, (FjjWA4N) null);
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public final Ab.XbU7b getDescriptor() {
        return descriptor;
    }

    @Override // p739yb.VI3TfJlk
    public final void serialize(Bb.XbU7b encoder, Action.OpenSprintBottomSheet value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        Ab.XbU7b xbU7b = descriptor;
        Bb.LNd998w lNd998wELbhX59K = encoder.eLbhX59K(xbU7b);
        Action.OpenSprintBottomSheet.write$Self$sprint_sdk_release(value, lNd998wELbhX59K, xbU7b);
        lNd998wELbhX59K.aXYSYCVY(xbU7b);
    }

    @Override // Cb.GMtmhHQ
    public /* bridge */ /* synthetic */ p739yb.AAnYcst[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
