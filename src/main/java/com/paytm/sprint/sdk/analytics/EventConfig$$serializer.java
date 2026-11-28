package com.paytm.sprint.sdk.analytics;

import Cb.FjjWA4N;
import Cb.GMtmhHQ;
import Cb.HUwff;
import Cb.KpPYc30;
import Cb.RNKsLmd;
import Cb.YcaGN;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;
import p739yb.AXWzg4r;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/paytm/sprint/sdk/analytics/EventConfig.$serializer", "LCb/GMtmhHQ;", "Lcom/paytm/sprint/sdk/analytics/EventConfig;", "<init>", "()V", "LBb/XbU7b;", "encoder", "value", "", "serialize", "(LBb/XbU7b;Lcom/paytm/sprint/sdk/analytics/EventConfig;)V", "LBb/N1vNRFSd;", "decoder", "deserialize", "(LBb/N1vNRFSd;)Lcom/paytm/sprint/sdk/analytics/EventConfig;", "", "Lyb/AAnYcst;", "childSerializers", "()[Lyb/AAnYcst;", "LAb/XbU7b;", "descriptor", "LAb/XbU7b;", "getDescriptor", "()LAb/XbU7b;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public /* synthetic */ class EventConfig$$serializer implements GMtmhHQ {
    public static final int $stable;
    public static final EventConfig$$serializer INSTANCE;
    private static final Ab.XbU7b descriptor;

    static {
        EventConfig$$serializer eventConfig$$serializer = new EventConfig$$serializer();
        INSTANCE = eventConfig$$serializer;
        $stable = 8;
        KpPYc30 kpPYc30 = new KpPYc30("com.paytm.sprint.sdk.analytics.EventConfig", eventConfig$$serializer, 7);
        kpPYc30.uYRSwDm("eventName", true);
        kpPYc30.uYRSwDm("condition", true);
        kpPYc30.uYRSwDm("properties", true);
        kpPYc30.uYRSwDm(SFConstants.THRESHOLD, true);
        kpPYc30.uYRSwDm("debounceMs", true);
        kpPYc30.uYRSwDm("once", true);
        kpPYc30.uYRSwDm("customPayloadTag", true);
        descriptor = kpPYc30;
    }

    private EventConfig$$serializer() {
    }

    @Override // Cb.GMtmhHQ
    public final p739yb.AAnYcst[] childSerializers() {
        p739yb.AAnYcst[] aAnYcstArr = EventConfig.$childSerializers;
        HUwff hUwff = HUwff.eszJ2B0a;
        return new p739yb.AAnYcst[]{p768zb.MY3jR.mTWLV(hUwff), p768zb.MY3jR.mTWLV(hUwff), aAnYcstArr[2], p768zb.MY3jR.mTWLV(RNKsLmd.eszJ2B0a), p768zb.MY3jR.mTWLV(YcaGN.eszJ2B0a), p768zb.MY3jR.mTWLV(hUwff), p768zb.MY3jR.mTWLV(hUwff)};
    }

    @Override // p739yb.MY3jR
    public final EventConfig deserialize(Bb.N1vNRFSd decoder) {
        int i10;
        String str;
        String str2;
        String str3;
        String str4;
        Map map;
        Integer num;
        Long l10;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Ab.XbU7b xbU7b = descriptor;
        Bb.RFQ3AA8 rfq3aa8ELbhX59K = decoder.eLbhX59K(xbU7b);
        p739yb.AAnYcst[] aAnYcstArr = EventConfig.$childSerializers;
        int i11 = 6;
        int i12 = 2;
        String str5 = null;
        if (rfq3aa8ELbhX59K.rjljd6i()) {
            HUwff hUwff = HUwff.eszJ2B0a;
            String str6 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 0, hUwff, null);
            String str7 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 1, hUwff, null);
            Map map2 = (Map) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, 2, aAnYcstArr[2], null);
            Integer num2 = (Integer) rfq3aa8ELbhX59K.fk0tr(xbU7b, 3, RNKsLmd.eszJ2B0a, null);
            Long l11 = (Long) rfq3aa8ELbhX59K.fk0tr(xbU7b, 4, YcaGN.eszJ2B0a, null);
            String str8 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 5, hUwff, null);
            map = map2;
            str = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 6, hUwff, null);
            i10 = 127;
            str2 = str8;
            num = num2;
            l10 = l11;
            str4 = str7;
            str3 = str6;
        } else {
            boolean z10 = true;
            int i13 = 0;
            String str9 = null;
            String str10 = null;
            String str11 = null;
            Map map3 = null;
            Integer num3 = null;
            Long l12 = null;
            while (z10) {
                int i14 = i12;
                int iC1pvtY = rfq3aa8ELbhX59K.c1pvtY(xbU7b);
                switch (iC1pvtY) {
                    case -1:
                        z10 = false;
                        i11 = 6;
                        i12 = 2;
                        break;
                    case 0:
                        str5 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 0, HUwff.eszJ2B0a, str5);
                        i13 |= 1;
                        i11 = 6;
                        i12 = 2;
                        break;
                    case 1:
                        str11 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 1, HUwff.eszJ2B0a, str11);
                        i13 |= 2;
                        i11 = 6;
                        i12 = 2;
                        break;
                    case 2:
                        map3 = (Map) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, i14, aAnYcstArr[i14], map3);
                        i13 |= 4;
                        i12 = i14;
                        i11 = 6;
                        break;
                    case 3:
                        num3 = (Integer) rfq3aa8ELbhX59K.fk0tr(xbU7b, 3, RNKsLmd.eszJ2B0a, num3);
                        i13 |= 8;
                        i12 = i14;
                        break;
                    case 4:
                        l12 = (Long) rfq3aa8ELbhX59K.fk0tr(xbU7b, 4, YcaGN.eszJ2B0a, l12);
                        i13 |= 16;
                        i12 = i14;
                        break;
                    case 5:
                        str10 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 5, HUwff.eszJ2B0a, str10);
                        i13 |= 32;
                        i12 = i14;
                        break;
                    case 6:
                        str9 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, i11, HUwff.eszJ2B0a, str9);
                        i13 |= 64;
                        i12 = i14;
                        break;
                    default:
                        throw new AXWzg4r(iC1pvtY);
                }
            }
            i10 = i13;
            str = str9;
            str2 = str10;
            str3 = str5;
            str4 = str11;
            map = map3;
            num = num3;
            l10 = l12;
        }
        rfq3aa8ELbhX59K.aXYSYCVY(xbU7b);
        return new EventConfig(i10, str3, str4, map, num, l10, str2, str, (FjjWA4N) null);
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public final Ab.XbU7b getDescriptor() {
        return descriptor;
    }

    @Override // p739yb.VI3TfJlk
    public final void serialize(Bb.XbU7b encoder, EventConfig value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        Ab.XbU7b xbU7b = descriptor;
        Bb.LNd998w lNd998wELbhX59K = encoder.eLbhX59K(xbU7b);
        EventConfig.write$Self$sprint_sdk_release(value, lNd998wELbhX59K, xbU7b);
        lNd998wELbhX59K.aXYSYCVY(xbU7b);
    }

    @Override // Cb.GMtmhHQ
    public /* bridge */ /* synthetic */ p739yb.AAnYcst[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
