package com.paytm.sprint.sdk.sdui.actions;

import Cb.FjjWA4N;
import Cb.HUwff;
import Cb.KpPYc30;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/paytm/sprint/sdk/sdui/actions/Action.ShowDialog.$serializer", "LCb/GMtmhHQ;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$ShowDialog;", "<init>", "()V", "LBb/XbU7b;", "encoder", "value", "", "serialize", "(LBb/XbU7b;Lcom/paytm/sprint/sdk/sdui/actions/Action$ShowDialog;)V", "LBb/N1vNRFSd;", "decoder", "deserialize", "(LBb/N1vNRFSd;)Lcom/paytm/sprint/sdk/sdui/actions/Action$ShowDialog;", "", "Lyb/AAnYcst;", "childSerializers", "()[Lyb/AAnYcst;", "LAb/XbU7b;", "descriptor", "LAb/XbU7b;", "getDescriptor", "()LAb/XbU7b;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public /* synthetic */ class Action$ShowDialog$$serializer implements Cb.GMtmhHQ {
    public static final int $stable;
    public static final Action$ShowDialog$$serializer INSTANCE;
    private static final Ab.XbU7b descriptor;

    static {
        Action$ShowDialog$$serializer action$ShowDialog$$serializer = new Action$ShowDialog$$serializer();
        INSTANCE = action$ShowDialog$$serializer;
        $stable = 8;
        KpPYc30 kpPYc30 = new KpPYc30("showDialog", action$ShowDialog$$serializer, 7);
        kpPYc30.uYRSwDm("title", false);
        kpPYc30.uYRSwDm("message", false);
        kpPYc30.uYRSwDm("confirmText", true);
        kpPYc30.uYRSwDm("cancelText", true);
        kpPYc30.uYRSwDm("condition", true);
        kpPYc30.uYRSwDm("onConfirm", true);
        kpPYc30.uYRSwDm("onCancel", true);
        descriptor = kpPYc30;
    }

    private Action$ShowDialog$$serializer() {
    }

    @Override // Cb.GMtmhHQ
    public final p739yb.AAnYcst[] childSerializers() {
        p739yb.AAnYcst[] aAnYcstArr = Action.ShowDialog.$childSerializers;
        HUwff hUwff = HUwff.eszJ2B0a;
        return new p739yb.AAnYcst[]{hUwff, hUwff, hUwff, p768zb.MY3jR.mTWLV(hUwff), p768zb.MY3jR.mTWLV(hUwff), aAnYcstArr[5], aAnYcstArr[6]};
    }

    @Override // p739yb.MY3jR
    public final Action.ShowDialog deserialize(Bb.N1vNRFSd decoder) {
        int i10;
        List list;
        List list2;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Ab.XbU7b xbU7b = descriptor;
        Bb.RFQ3AA8 rfq3aa8ELbhX59K = decoder.eLbhX59K(xbU7b);
        p739yb.AAnYcst[] aAnYcstArr = Action.ShowDialog.$childSerializers;
        String strDUI84 = null;
        if (rfq3aa8ELbhX59K.rjljd6i()) {
            String strDUI85 = rfq3aa8ELbhX59K.dUI84(xbU7b, 0);
            String strDUI86 = rfq3aa8ELbhX59K.dUI84(xbU7b, 1);
            String strDUI87 = rfq3aa8ELbhX59K.dUI84(xbU7b, 2);
            HUwff hUwff = HUwff.eszJ2B0a;
            String str6 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 3, hUwff, null);
            String str7 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 4, hUwff, null);
            List list3 = (List) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, 5, aAnYcstArr[5], null);
            list = (List) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, 6, aAnYcstArr[6], null);
            str = strDUI85;
            str4 = str6;
            str5 = str7;
            str3 = strDUI87;
            i10 = 127;
            list2 = list3;
            str2 = strDUI86;
        } else {
            boolean z10 = true;
            int i11 = 0;
            List list4 = null;
            List list5 = null;
            String strDUI88 = null;
            String strDUI89 = null;
            String str8 = null;
            String str9 = null;
            while (z10) {
                int iC1pvtY = rfq3aa8ELbhX59K.c1pvtY(xbU7b);
                switch (iC1pvtY) {
                    case -1:
                        z10 = false;
                        break;
                    case 0:
                        i11 |= 1;
                        strDUI84 = rfq3aa8ELbhX59K.dUI84(xbU7b, 0);
                        continue;
                    case 1:
                        i11 |= 2;
                        strDUI88 = rfq3aa8ELbhX59K.dUI84(xbU7b, 1);
                        continue;
                    case 2:
                        strDUI89 = rfq3aa8ELbhX59K.dUI84(xbU7b, 2);
                        i11 |= 4;
                        continue;
                    case 3:
                        str8 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 3, HUwff.eszJ2B0a, str8);
                        i11 |= 8;
                        break;
                    case 4:
                        str9 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 4, HUwff.eszJ2B0a, str9);
                        i11 |= 16;
                        break;
                    case 5:
                        list5 = (List) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, 5, aAnYcstArr[5], list5);
                        i11 |= 32;
                        break;
                    case 6:
                        list4 = (List) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, 6, aAnYcstArr[6], list4);
                        i11 |= 64;
                        break;
                    default:
                        throw new p739yb.AXWzg4r(iC1pvtY);
                }
            }
            i10 = i11;
            list = list4;
            list2 = list5;
            str = strDUI84;
            str2 = strDUI88;
            str3 = strDUI89;
            str4 = str8;
            str5 = str9;
        }
        rfq3aa8ELbhX59K.aXYSYCVY(xbU7b);
        return new Action.ShowDialog(i10, str, str2, str3, str4, str5, list2, list, (FjjWA4N) null);
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public final Ab.XbU7b getDescriptor() {
        return descriptor;
    }

    @Override // p739yb.VI3TfJlk
    public final void serialize(Bb.XbU7b encoder, Action.ShowDialog value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        Ab.XbU7b xbU7b = descriptor;
        Bb.LNd998w lNd998wELbhX59K = encoder.eLbhX59K(xbU7b);
        Action.ShowDialog.write$Self$sprint_sdk_release(value, lNd998wELbhX59K, xbU7b);
        lNd998wELbhX59K.aXYSYCVY(xbU7b);
    }

    @Override // Cb.GMtmhHQ
    public /* bridge */ /* synthetic */ p739yb.AAnYcst[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
