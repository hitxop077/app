package com.paytm.sprint.sdk.sdui.actions;

import Cb.FjjWA4N;
import Cb.HUwff;
import Cb.KpPYc30;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/paytm/sprint/sdk/sdui/actions/Action.HttpRequest.$serializer", "LCb/GMtmhHQ;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$HttpRequest;", "<init>", "()V", "LBb/XbU7b;", "encoder", "value", "", "serialize", "(LBb/XbU7b;Lcom/paytm/sprint/sdk/sdui/actions/Action$HttpRequest;)V", "LBb/N1vNRFSd;", "decoder", "deserialize", "(LBb/N1vNRFSd;)Lcom/paytm/sprint/sdk/sdui/actions/Action$HttpRequest;", "", "Lyb/AAnYcst;", "childSerializers", "()[Lyb/AAnYcst;", "LAb/XbU7b;", "descriptor", "LAb/XbU7b;", "getDescriptor", "()LAb/XbU7b;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public /* synthetic */ class Action$HttpRequest$$serializer implements Cb.GMtmhHQ {
    public static final int $stable;
    public static final Action$HttpRequest$$serializer INSTANCE;
    private static final Ab.XbU7b descriptor;

    static {
        Action$HttpRequest$$serializer action$HttpRequest$$serializer = new Action$HttpRequest$$serializer();
        INSTANCE = action$HttpRequest$$serializer;
        $stable = 8;
        KpPYc30 kpPYc30 = new KpPYc30("httpRequest", action$HttpRequest$$serializer, 7);
        kpPYc30.uYRSwDm("url", false);
        kpPYc30.uYRSwDm("method", true);
        kpPYc30.uYRSwDm("headers", true);
        kpPYc30.uYRSwDm(ScanNPayPaymentsConstants.BODY, true);
        kpPYc30.uYRSwDm("condition", true);
        kpPYc30.uYRSwDm("onSuccess", true);
        kpPYc30.uYRSwDm("onFailure", true);
        descriptor = kpPYc30;
    }

    private Action$HttpRequest$$serializer() {
    }

    @Override // Cb.GMtmhHQ
    public final p739yb.AAnYcst[] childSerializers() {
        p739yb.AAnYcst[] aAnYcstArr = Action.HttpRequest.$childSerializers;
        HUwff hUwff = HUwff.eszJ2B0a;
        return new p739yb.AAnYcst[]{hUwff, hUwff, aAnYcstArr[2], p768zb.MY3jR.mTWLV(hUwff), p768zb.MY3jR.mTWLV(hUwff), aAnYcstArr[5], aAnYcstArr[6]};
    }

    @Override // p739yb.MY3jR
    public final Action.HttpRequest deserialize(Bb.N1vNRFSd decoder) {
        int i10;
        List list;
        List list2;
        String str;
        String str2;
        Map map;
        String str3;
        String str4;
        int i11;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Ab.XbU7b xbU7b = descriptor;
        Bb.RFQ3AA8 rfq3aa8ELbhX59K = decoder.eLbhX59K(xbU7b);
        p739yb.AAnYcst[] aAnYcstArr = Action.HttpRequest.$childSerializers;
        int i12 = 3;
        int i13 = 2;
        String strDUI84 = null;
        if (rfq3aa8ELbhX59K.rjljd6i()) {
            String strDUI85 = rfq3aa8ELbhX59K.dUI84(xbU7b, 0);
            String strDUI86 = rfq3aa8ELbhX59K.dUI84(xbU7b, 1);
            Map map2 = (Map) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, 2, aAnYcstArr[2], null);
            HUwff hUwff = HUwff.eszJ2B0a;
            String str5 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 3, hUwff, null);
            String str6 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 4, hUwff, null);
            List list3 = (List) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, 5, aAnYcstArr[5], null);
            list = (List) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, 6, aAnYcstArr[6], null);
            str = strDUI85;
            str3 = str5;
            str4 = str6;
            i10 = 127;
            list2 = list3;
            map = map2;
            str2 = strDUI86;
        } else {
            boolean z10 = true;
            int i14 = 0;
            List list4 = null;
            List list5 = null;
            String strDUI87 = null;
            Map map3 = null;
            String str7 = null;
            String str8 = null;
            while (z10) {
                int i15 = i13;
                int iC1pvtY = rfq3aa8ELbhX59K.c1pvtY(xbU7b);
                switch (iC1pvtY) {
                    case -1:
                        z10 = false;
                        i13 = i15;
                        break;
                    case 0:
                        i14 |= 1;
                        i13 = i15;
                        strDUI84 = rfq3aa8ELbhX59K.dUI84(xbU7b, 0);
                        i12 = 3;
                        break;
                    case 1:
                        i11 = i15;
                        strDUI87 = rfq3aa8ELbhX59K.dUI84(xbU7b, 1);
                        i14 |= 2;
                        i13 = i11;
                        i12 = 3;
                        break;
                    case 2:
                        i11 = i15;
                        map3 = (Map) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, i11, aAnYcstArr[i15], map3);
                        i14 |= 4;
                        i13 = i11;
                        i12 = 3;
                        break;
                    case 3:
                        str7 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, i12, HUwff.eszJ2B0a, str7);
                        i14 |= 8;
                        i13 = i15;
                        break;
                    case 4:
                        str8 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 4, HUwff.eszJ2B0a, str8);
                        i14 |= 16;
                        i13 = i15;
                        break;
                    case 5:
                        list5 = (List) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, 5, aAnYcstArr[5], list5);
                        i14 |= 32;
                        i13 = i15;
                        break;
                    case 6:
                        list4 = (List) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, 6, aAnYcstArr[6], list4);
                        i14 |= 64;
                        i13 = i15;
                        break;
                    default:
                        throw new p739yb.AXWzg4r(iC1pvtY);
                }
            }
            i10 = i14;
            list = list4;
            list2 = list5;
            str = strDUI84;
            str2 = strDUI87;
            map = map3;
            str3 = str7;
            str4 = str8;
        }
        rfq3aa8ELbhX59K.aXYSYCVY(xbU7b);
        return new Action.HttpRequest(i10, str, str2, map, str3, str4, list2, list, (FjjWA4N) null);
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public final Ab.XbU7b getDescriptor() {
        return descriptor;
    }

    @Override // p739yb.VI3TfJlk
    public final void serialize(Bb.XbU7b encoder, Action.HttpRequest value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        Ab.XbU7b xbU7b = descriptor;
        Bb.LNd998w lNd998wELbhX59K = encoder.eLbhX59K(xbU7b);
        Action.HttpRequest.write$Self$sprint_sdk_release(value, lNd998wELbhX59K, xbU7b);
        lNd998wELbhX59K.aXYSYCVY(xbU7b);
    }

    @Override // Cb.GMtmhHQ
    public /* bridge */ /* synthetic */ p739yb.AAnYcst[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
