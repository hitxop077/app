package com.paytm.sprint.sdk.analytics;

import Cb.GMtmhHQ;
import Cb.HUwff;
import Cb.KpPYc30;
import Cb.YcaGN;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import p739yb.AXWzg4r;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/paytm/sprint/sdk/analytics/AnalyticsPayload.$serializer", "LCb/GMtmhHQ;", "Lcom/paytm/sprint/sdk/analytics/AnalyticsPayload;", "<init>", "()V", "LBb/XbU7b;", "encoder", "value", "", "serialize", "(LBb/XbU7b;Lcom/paytm/sprint/sdk/analytics/AnalyticsPayload;)V", "LBb/N1vNRFSd;", "decoder", "deserialize", "(LBb/N1vNRFSd;)Lcom/paytm/sprint/sdk/analytics/AnalyticsPayload;", "", "Lyb/AAnYcst;", "childSerializers", "()[Lyb/AAnYcst;", "LAb/XbU7b;", "descriptor", "LAb/XbU7b;", "getDescriptor", "()LAb/XbU7b;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public /* synthetic */ class AnalyticsPayload$$serializer implements GMtmhHQ {
    public static final int $stable;
    public static final AnalyticsPayload$$serializer INSTANCE;
    private static final Ab.XbU7b descriptor;

    static {
        AnalyticsPayload$$serializer analyticsPayload$$serializer = new AnalyticsPayload$$serializer();
        INSTANCE = analyticsPayload$$serializer;
        $stable = 8;
        KpPYc30 kpPYc30 = new KpPYc30("com.paytm.sprint.sdk.analytics.AnalyticsPayload", analyticsPayload$$serializer, 7);
        kpPYc30.uYRSwDm("eventName", false);
        kpPYc30.uYRSwDm("eventType", false);
        kpPYc30.uYRSwDm("timestamp", false);
        kpPYc30.uYRSwDm("component", false);
        kpPYc30.uYRSwDm("interaction", false);
        kpPYc30.uYRSwDm("properties", false);
        kpPYc30.uYRSwDm("data", false);
        descriptor = kpPYc30;
    }

    private AnalyticsPayload$$serializer() {
    }

    @Override // Cb.GMtmhHQ
    public final p739yb.AAnYcst[] childSerializers() {
        p739yb.AAnYcst[] aAnYcstArr = AnalyticsPayload.$childSerializers;
        p739yb.AAnYcst aAnYcst = aAnYcstArr[4];
        p739yb.AAnYcst aAnYcst2 = aAnYcstArr[5];
        p739yb.AAnYcst aAnYcstMTWLV = p768zb.MY3jR.mTWLV(Db.Gyx10a.eszJ2B0a);
        HUwff hUwff = HUwff.eszJ2B0a;
        return new p739yb.AAnYcst[]{hUwff, hUwff, YcaGN.eszJ2B0a, ComponentInfo$$serializer.INSTANCE, aAnYcst, aAnYcst2, aAnYcstMTWLV};
    }

    @Override // p739yb.MY3jR
    public final AnalyticsPayload deserialize(Bb.N1vNRFSd decoder) {
        int i10;
        JsonElement jsonElement;
        String str;
        String str2;
        ComponentInfo componentInfo;
        InteractionInfo interactionInfo;
        Map map;
        long j10;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Ab.XbU7b xbU7b = descriptor;
        Bb.RFQ3AA8 rfq3aa8ELbhX59K = decoder.eLbhX59K(xbU7b);
        p739yb.AAnYcst[] aAnYcstArr = AnalyticsPayload.$childSerializers;
        String strDUI84 = null;
        if (rfq3aa8ELbhX59K.rjljd6i()) {
            String strDUI85 = rfq3aa8ELbhX59K.dUI84(xbU7b, 0);
            String strDUI86 = rfq3aa8ELbhX59K.dUI84(xbU7b, 1);
            long jRtsRj = rfq3aa8ELbhX59K.rtsRj(xbU7b, 2);
            ComponentInfo componentInfo2 = (ComponentInfo) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, 3, ComponentInfo$$serializer.INSTANCE, null);
            InteractionInfo interactionInfo2 = (InteractionInfo) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, 4, aAnYcstArr[4], null);
            map = (Map) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, 5, aAnYcstArr[5], null);
            str = strDUI85;
            jsonElement = (JsonElement) rfq3aa8ELbhX59K.fk0tr(xbU7b, 6, Db.Gyx10a.eszJ2B0a, null);
            componentInfo = componentInfo2;
            interactionInfo = interactionInfo2;
            i10 = 127;
            str2 = strDUI86;
            j10 = jRtsRj;
        } else {
            boolean z10 = true;
            int i11 = 0;
            JsonElement jsonElement2 = null;
            InteractionInfo interactionInfo3 = null;
            Map map2 = null;
            long jRtsRj2 = 0;
            String strDUI87 = null;
            ComponentInfo componentInfo3 = null;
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
                        strDUI87 = rfq3aa8ELbhX59K.dUI84(xbU7b, 1);
                        i11 |= 2;
                        continue;
                    case 2:
                        jRtsRj2 = rfq3aa8ELbhX59K.rtsRj(xbU7b, 2);
                        i11 |= 4;
                        break;
                    case 3:
                        componentInfo3 = (ComponentInfo) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, 3, ComponentInfo$$serializer.INSTANCE, componentInfo3);
                        i11 |= 8;
                        break;
                    case 4:
                        interactionInfo3 = (InteractionInfo) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, 4, aAnYcstArr[4], interactionInfo3);
                        i11 |= 16;
                        break;
                    case 5:
                        map2 = (Map) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, 5, aAnYcstArr[5], map2);
                        i11 |= 32;
                        break;
                    case 6:
                        jsonElement2 = (JsonElement) rfq3aa8ELbhX59K.fk0tr(xbU7b, 6, Db.Gyx10a.eszJ2B0a, jsonElement2);
                        i11 |= 64;
                        break;
                    default:
                        throw new AXWzg4r(iC1pvtY);
                }
            }
            i10 = i11;
            jsonElement = jsonElement2;
            str = strDUI84;
            str2 = strDUI87;
            componentInfo = componentInfo3;
            interactionInfo = interactionInfo3;
            map = map2;
            j10 = jRtsRj2;
        }
        rfq3aa8ELbhX59K.aXYSYCVY(xbU7b);
        return new AnalyticsPayload(i10, str, str2, j10, componentInfo, interactionInfo, map, jsonElement, null);
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public final Ab.XbU7b getDescriptor() {
        return descriptor;
    }

    @Override // p739yb.VI3TfJlk
    public final void serialize(Bb.XbU7b encoder, AnalyticsPayload value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        Ab.XbU7b xbU7b = descriptor;
        Bb.LNd998w lNd998wELbhX59K = encoder.eLbhX59K(xbU7b);
        AnalyticsPayload.write$Self$sprint_sdk_release(value, lNd998wELbhX59K, xbU7b);
        lNd998wELbhX59K.aXYSYCVY(xbU7b);
    }

    @Override // Cb.GMtmhHQ
    public /* bridge */ /* synthetic */ p739yb.AAnYcst[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
