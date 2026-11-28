package com.paytm.sprint.sdk.analytics;

import Cb.GMtmhHQ;
import Cb.KpPYc30;
import Cb.RNKsLmd;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p739yb.AXWzg4r;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/paytm/sprint/sdk/analytics/InteractionInfo.ItemClick.$serializer", "LCb/GMtmhHQ;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo$ItemClick;", "<init>", "()V", "LBb/XbU7b;", "encoder", "value", "", "serialize", "(LBb/XbU7b;Lcom/paytm/sprint/sdk/analytics/InteractionInfo$ItemClick;)V", "LBb/N1vNRFSd;", "decoder", "deserialize", "(LBb/N1vNRFSd;)Lcom/paytm/sprint/sdk/analytics/InteractionInfo$ItemClick;", "", "Lyb/AAnYcst;", "childSerializers", "()[Lyb/AAnYcst;", "LAb/XbU7b;", "descriptor", "LAb/XbU7b;", "getDescriptor", "()LAb/XbU7b;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public /* synthetic */ class InteractionInfo$ItemClick$$serializer implements GMtmhHQ {
    public static final int $stable;
    public static final InteractionInfo$ItemClick$$serializer INSTANCE;
    private static final Ab.XbU7b descriptor;

    static {
        InteractionInfo$ItemClick$$serializer interactionInfo$ItemClick$$serializer = new InteractionInfo$ItemClick$$serializer();
        INSTANCE = interactionInfo$ItemClick$$serializer;
        $stable = 8;
        KpPYc30 kpPYc30 = new KpPYc30("itemClick", interactionInfo$ItemClick$$serializer, 2);
        kpPYc30.uYRSwDm("itemIndex", false);
        kpPYc30.uYRSwDm(TooltipItemAddressModel.TYPE_ITEM, false);
        descriptor = kpPYc30;
    }

    private InteractionInfo$ItemClick$$serializer() {
    }

    @Override // Cb.GMtmhHQ
    public final p739yb.AAnYcst[] childSerializers() {
        return new p739yb.AAnYcst[]{RNKsLmd.eszJ2B0a, Db.Gyx10a.eszJ2B0a};
    }

    @Override // p739yb.MY3jR
    public final InteractionInfo.ItemClick deserialize(Bb.N1vNRFSd decoder) {
        int iIvfTYNl;
        JsonElement jsonElement;
        int i10;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Ab.XbU7b xbU7b = descriptor;
        Bb.RFQ3AA8 rfq3aa8ELbhX59K = decoder.eLbhX59K(xbU7b);
        if (rfq3aa8ELbhX59K.rjljd6i()) {
            iIvfTYNl = rfq3aa8ELbhX59K.ivfTYNl(xbU7b, 0);
            jsonElement = (JsonElement) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, 1, Db.Gyx10a.eszJ2B0a, null);
            i10 = 3;
        } else {
            boolean z10 = true;
            iIvfTYNl = 0;
            int i11 = 0;
            JsonElement jsonElement2 = null;
            while (z10) {
                int iC1pvtY = rfq3aa8ELbhX59K.c1pvtY(xbU7b);
                if (iC1pvtY == -1) {
                    z10 = false;
                } else if (iC1pvtY == 0) {
                    iIvfTYNl = rfq3aa8ELbhX59K.ivfTYNl(xbU7b, 0);
                    i11 |= 1;
                } else {
                    if (iC1pvtY != 1) {
                        throw new AXWzg4r(iC1pvtY);
                    }
                    jsonElement2 = (JsonElement) rfq3aa8ELbhX59K.oyaOvpOs(xbU7b, 1, Db.Gyx10a.eszJ2B0a, jsonElement2);
                    i11 |= 2;
                }
            }
            jsonElement = jsonElement2;
            i10 = i11;
        }
        rfq3aa8ELbhX59K.aXYSYCVY(xbU7b);
        return new InteractionInfo.ItemClick(i10, iIvfTYNl, jsonElement, null);
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public final Ab.XbU7b getDescriptor() {
        return descriptor;
    }

    @Override // p739yb.VI3TfJlk
    public final void serialize(Bb.XbU7b encoder, InteractionInfo.ItemClick value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        Ab.XbU7b xbU7b = descriptor;
        Bb.LNd998w lNd998wELbhX59K = encoder.eLbhX59K(xbU7b);
        InteractionInfo.ItemClick.write$Self$sprint_sdk_release(value, lNd998wELbhX59K, xbU7b);
        lNd998wELbhX59K.aXYSYCVY(xbU7b);
    }

    @Override // Cb.GMtmhHQ
    public /* bridge */ /* synthetic */ p739yb.AAnYcst[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
