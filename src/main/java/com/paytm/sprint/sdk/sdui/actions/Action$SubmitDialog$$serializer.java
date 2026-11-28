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

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/paytm/sprint/sdk/sdui/actions/Action.SubmitDialog.$serializer", "LCb/GMtmhHQ;", "Lcom/paytm/sprint/sdk/sdui/actions/Action$SubmitDialog;", "<init>", "()V", "LBb/XbU7b;", "encoder", "value", "", "serialize", "(LBb/XbU7b;Lcom/paytm/sprint/sdk/sdui/actions/Action$SubmitDialog;)V", "LBb/N1vNRFSd;", "decoder", "deserialize", "(LBb/N1vNRFSd;)Lcom/paytm/sprint/sdk/sdui/actions/Action$SubmitDialog;", "", "Lyb/AAnYcst;", "childSerializers", "()[Lyb/AAnYcst;", "LAb/XbU7b;", "descriptor", "LAb/XbU7b;", "getDescriptor", "()LAb/XbU7b;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public /* synthetic */ class Action$SubmitDialog$$serializer implements Cb.GMtmhHQ {
    public static final int $stable;
    public static final Action$SubmitDialog$$serializer INSTANCE;
    private static final Ab.XbU7b descriptor;

    static {
        Action$SubmitDialog$$serializer action$SubmitDialog$$serializer = new Action$SubmitDialog$$serializer();
        INSTANCE = action$SubmitDialog$$serializer;
        $stable = 8;
        KpPYc30 kpPYc30 = new KpPYc30("submitDialog", action$SubmitDialog$$serializer, 4);
        kpPYc30.uYRSwDm("formId", true);
        kpPYc30.uYRSwDm("data", true);
        kpPYc30.uYRSwDm("actions", true);
        kpPYc30.uYRSwDm("condition", true);
        descriptor = kpPYc30;
    }

    private Action$SubmitDialog$$serializer() {
    }

    @Override // Cb.GMtmhHQ
    public final p739yb.AAnYcst[] childSerializers() {
        p739yb.AAnYcst[] aAnYcstArr = Action.SubmitDialog.$childSerializers;
        HUwff hUwff = HUwff.eszJ2B0a;
        return new p739yb.AAnYcst[]{p768zb.MY3jR.mTWLV(hUwff), aAnYcstArr[1], aAnYcstArr[2], p768zb.MY3jR.mTWLV(hUwff)};
    }

    @Override // p739yb.MY3jR
    public final Action.SubmitDialog deserialize(Bb.N1vNRFSd decoder) {
        int i10;
        String str;
        Map map;
        List list;
        String str2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Ab.XbU7b xbU7b = descriptor;
        Bb.RFQ3AA8 rfq3aa8ELbhX59K = decoder.eLbhX59K(xbU7b);
        p739yb.AAnYcst[] aAnYcstArr = Action.SubmitDialog.$childSerializers;
        String str3 = null;
        if (rfq3aa8ELbhX59K.rjljd6i()) {
            HUwff hUwff = HUwff.eszJ2B0a;
            String str4 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 0, hUwff, null);
            Map map2 = (Map) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, 1, aAnYcstArr[1], null);
            list = (List) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, 2, aAnYcstArr[2], null);
            str2 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 3, hUwff, null);
            i10 = 15;
            map = map2;
            str = str4;
        } else {
            boolean z10 = true;
            int i11 = 0;
            Map map3 = null;
            List list2 = null;
            String str5 = null;
            while (z10) {
                int iC1pvtY = rfq3aa8ELbhX59K.c1pvtY(xbU7b);
                if (iC1pvtY == -1) {
                    z10 = false;
                } else if (iC1pvtY == 0) {
                    str3 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 0, HUwff.eszJ2B0a, str3);
                    i11 |= 1;
                } else if (iC1pvtY == 1) {
                    map3 = (Map) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, 1, aAnYcstArr[1], map3);
                    i11 |= 2;
                } else if (iC1pvtY == 2) {
                    list2 = (List) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, 2, aAnYcstArr[2], list2);
                    i11 |= 4;
                } else {
                    if (iC1pvtY != 3) {
                        throw new p739yb.AXWzg4r(iC1pvtY);
                    }
                    str5 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 3, HUwff.eszJ2B0a, str5);
                    i11 |= 8;
                }
            }
            i10 = i11;
            str = str3;
            map = map3;
            list = list2;
            str2 = str5;
        }
        rfq3aa8ELbhX59K.aXYSYCVY(xbU7b);
        return new Action.SubmitDialog(i10, str, map, list, str2, (FjjWA4N) null);
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public final Ab.XbU7b getDescriptor() {
        return descriptor;
    }

    @Override // p739yb.VI3TfJlk
    public final void serialize(Bb.XbU7b encoder, Action.SubmitDialog value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        Ab.XbU7b xbU7b = descriptor;
        Bb.LNd998w lNd998wELbhX59K = encoder.eLbhX59K(xbU7b);
        Action.SubmitDialog.write$Self$sprint_sdk_release(value, lNd998wELbhX59K, xbU7b);
        lNd998wELbhX59K.aXYSYCVY(xbU7b);
    }

    @Override // Cb.GMtmhHQ
    public /* bridge */ /* synthetic */ p739yb.AAnYcst[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
