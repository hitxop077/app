package com.paytm.sprint.sdk.analytics;

import Cb.GMtmhHQ;
import Cb.KpPYc30;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.client.menusheet.adapter.SFMenuAdapter;
import p739yb.AXWzg4r;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/paytm/sprint/sdk/analytics/InteractionInfo.Toggle.$serializer", "LCb/GMtmhHQ;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Toggle;", "<init>", "()V", "LBb/XbU7b;", "encoder", "value", "", "serialize", "(LBb/XbU7b;Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Toggle;)V", "LBb/N1vNRFSd;", "decoder", "deserialize", "(LBb/N1vNRFSd;)Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Toggle;", "", "Lyb/AAnYcst;", "childSerializers", "()[Lyb/AAnYcst;", "LAb/XbU7b;", "descriptor", "LAb/XbU7b;", "getDescriptor", "()LAb/XbU7b;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public /* synthetic */ class InteractionInfo$Toggle$$serializer implements GMtmhHQ {
    public static final int $stable;
    public static final InteractionInfo$Toggle$$serializer INSTANCE;
    private static final Ab.XbU7b descriptor;

    static {
        InteractionInfo$Toggle$$serializer interactionInfo$Toggle$$serializer = new InteractionInfo$Toggle$$serializer();
        INSTANCE = interactionInfo$Toggle$$serializer;
        $stable = 8;
        KpPYc30 kpPYc30 = new KpPYc30(SFMenuAdapter.ITEM_TYPE_TOGGLE_STRING, interactionInfo$Toggle$$serializer, 2);
        kpPYc30.uYRSwDm("value", false);
        kpPYc30.uYRSwDm("previousValue", false);
        descriptor = kpPYc30;
    }

    private InteractionInfo$Toggle$$serializer() {
    }

    @Override // Cb.GMtmhHQ
    public final p739yb.AAnYcst[] childSerializers() {
        Cb.GU39Hcg gU39Hcg = Cb.GU39Hcg.eszJ2B0a;
        return new p739yb.AAnYcst[]{gU39Hcg, gU39Hcg};
    }

    @Override // p739yb.MY3jR
    public final InteractionInfo.Toggle deserialize(Bb.N1vNRFSd decoder) {
        boolean zJdF33N;
        boolean zJdF33N2;
        int i10;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Ab.XbU7b xbU7b = descriptor;
        Bb.RFQ3AA8 rfq3aa8ELbhX59K = decoder.eLbhX59K(xbU7b);
        if (rfq3aa8ELbhX59K.rjljd6i()) {
            zJdF33N = rfq3aa8ELbhX59K.jdF33N(xbU7b, 0);
            zJdF33N2 = rfq3aa8ELbhX59K.jdF33N(xbU7b, 1);
            i10 = 3;
        } else {
            boolean z10 = true;
            zJdF33N = false;
            boolean zJdF33N3 = false;
            int i11 = 0;
            while (z10) {
                int iC1pvtY = rfq3aa8ELbhX59K.c1pvtY(xbU7b);
                if (iC1pvtY == -1) {
                    z10 = false;
                } else if (iC1pvtY == 0) {
                    zJdF33N = rfq3aa8ELbhX59K.jdF33N(xbU7b, 0);
                    i11 |= 1;
                } else {
                    if (iC1pvtY != 1) {
                        throw new AXWzg4r(iC1pvtY);
                    }
                    zJdF33N3 = rfq3aa8ELbhX59K.jdF33N(xbU7b, 1);
                    i11 |= 2;
                }
            }
            zJdF33N2 = zJdF33N3;
            i10 = i11;
        }
        rfq3aa8ELbhX59K.aXYSYCVY(xbU7b);
        return new InteractionInfo.Toggle(i10, zJdF33N, zJdF33N2, null);
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public final Ab.XbU7b getDescriptor() {
        return descriptor;
    }

    @Override // p739yb.VI3TfJlk
    public final void serialize(Bb.XbU7b encoder, InteractionInfo.Toggle value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        Ab.XbU7b xbU7b = descriptor;
        Bb.LNd998w lNd998wELbhX59K = encoder.eLbhX59K(xbU7b);
        InteractionInfo.Toggle.write$Self$sprint_sdk_release(value, lNd998wELbhX59K, xbU7b);
        lNd998wELbhX59K.aXYSYCVY(xbU7b);
    }

    @Override // Cb.GMtmhHQ
    public /* bridge */ /* synthetic */ p739yb.AAnYcst[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
