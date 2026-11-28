package com.paytm.sprint.sdk;

import com.paytm.sprint.sdk.sdui.actions.MetaCommandsSerializer;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/paytm/sprint/sdk/DeeplinkLayoutConfig.$serializer", "LCb/GMtmhHQ;", "Lcom/paytm/sprint/sdk/DeeplinkLayoutConfig;", "<init>", "()V", "LBb/XbU7b;", "encoder", "value", "", "serialize", "(LBb/XbU7b;Lcom/paytm/sprint/sdk/DeeplinkLayoutConfig;)V", "LBb/N1vNRFSd;", "decoder", "deserialize", "(LBb/N1vNRFSd;)Lcom/paytm/sprint/sdk/DeeplinkLayoutConfig;", "", "Lyb/AAnYcst;", "childSerializers", "()[Lyb/AAnYcst;", "LAb/XbU7b;", "descriptor", "LAb/XbU7b;", "getDescriptor", "()LAb/XbU7b;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public /* synthetic */ class DeeplinkLayoutConfig$$serializer implements Cb.GMtmhHQ {
    public static final int $stable;
    public static final DeeplinkLayoutConfig$$serializer INSTANCE;
    private static final Ab.XbU7b descriptor;

    static {
        DeeplinkLayoutConfig$$serializer deeplinkLayoutConfig$$serializer = new DeeplinkLayoutConfig$$serializer();
        INSTANCE = deeplinkLayoutConfig$$serializer;
        $stable = 8;
        Cb.KpPYc30 kpPYc30 = new Cb.KpPYc30("com.paytm.sprint.sdk.DeeplinkLayoutConfig", deeplinkLayoutConfig$$serializer, 5);
        kpPYc30.uYRSwDm("u", true);
        kpPYc30.uYRSwDm("ut", true);
        kpPYc30.uYRSwDm("t", true);
        kpPYc30.uYRSwDm("c", true);
        kpPYc30.uYRSwDm(p497q7.SFMiYa.CHANNELS_MERCHANT_TYPE, true);
        descriptor = kpPYc30;
    }

    private DeeplinkLayoutConfig$$serializer() {
    }

    @Override // Cb.GMtmhHQ
    public final p739yb.AAnYcst[] childSerializers() {
        Cb.HUwff hUwff = Cb.HUwff.eszJ2B0a;
        return new p739yb.AAnYcst[]{p768zb.MY3jR.mTWLV(hUwff), p768zb.MY3jR.mTWLV(hUwff), p768zb.MY3jR.mTWLV(hUwff), p768zb.MY3jR.mTWLV(hUwff), MetaCommandsSerializer.INSTANCE};
    }

    @Override // p739yb.MY3jR
    public final DeeplinkLayoutConfig deserialize(Bb.N1vNRFSd decoder) {
        int i10;
        String str;
        String str2;
        String str3;
        String str4;
        Map map;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Ab.XbU7b xbU7b = descriptor;
        Bb.RFQ3AA8 rfq3aa8ELbhX59K = decoder.eLbhX59K(xbU7b);
        String str5 = null;
        if (rfq3aa8ELbhX59K.rjljd6i()) {
            Cb.HUwff hUwff = Cb.HUwff.eszJ2B0a;
            String str6 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 0, hUwff, null);
            String str7 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 1, hUwff, null);
            String str8 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 2, hUwff, null);
            str4 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 3, hUwff, null);
            map = (Map) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, 4, MetaCommandsSerializer.INSTANCE, null);
            i10 = 31;
            str3 = str8;
            str2 = str7;
            str = str6;
        } else {
            boolean z10 = true;
            int i11 = 0;
            String str9 = null;
            String str10 = null;
            String str11 = null;
            Map map2 = null;
            while (z10) {
                int iC1pvtY = rfq3aa8ELbhX59K.c1pvtY(xbU7b);
                if (iC1pvtY == -1) {
                    z10 = false;
                } else if (iC1pvtY == 0) {
                    str5 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 0, Cb.HUwff.eszJ2B0a, str5);
                    i11 |= 1;
                } else if (iC1pvtY == 1) {
                    str9 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 1, Cb.HUwff.eszJ2B0a, str9);
                    i11 |= 2;
                } else if (iC1pvtY == 2) {
                    str10 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 2, Cb.HUwff.eszJ2B0a, str10);
                    i11 |= 4;
                } else if (iC1pvtY == 3) {
                    str11 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 3, Cb.HUwff.eszJ2B0a, str11);
                    i11 |= 8;
                } else {
                    if (iC1pvtY != 4) {
                        throw new p739yb.AXWzg4r(iC1pvtY);
                    }
                    map2 = (Map) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, 4, MetaCommandsSerializer.INSTANCE, map2);
                    i11 |= 16;
                }
            }
            i10 = i11;
            str = str5;
            str2 = str9;
            str3 = str10;
            str4 = str11;
            map = map2;
        }
        rfq3aa8ELbhX59K.aXYSYCVY(xbU7b);
        return new DeeplinkLayoutConfig(i10, str, str2, str3, str4, map, (Cb.FjjWA4N) null);
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public final Ab.XbU7b getDescriptor() {
        return descriptor;
    }

    @Override // p739yb.VI3TfJlk
    public final void serialize(Bb.XbU7b encoder, DeeplinkLayoutConfig value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        Ab.XbU7b xbU7b = descriptor;
        Bb.LNd998w lNd998wELbhX59K = encoder.eLbhX59K(xbU7b);
        DeeplinkLayoutConfig.write$Self$sprint_sdk_release(value, lNd998wELbhX59K, xbU7b);
        lNd998wELbhX59K.aXYSYCVY(xbU7b);
    }

    @Override // Cb.GMtmhHQ
    public /* bridge */ /* synthetic */ p739yb.AAnYcst[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
