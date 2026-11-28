package net.one97.paytm.common.entity.vipcashback;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u0007\u001a\u00020\u0005J\u0010\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u0001J\u0016\u0010\u000e\u001a\u00020\t2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010J\u0006\u0010\u0012\u001a\u00020\tJ\u000e\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0005R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lnet/one97/paytm/common/entity/vipcashback/GoldCoinShareConfigStore;", "", "<init>", "()V", "cached", "Lnet/one97/paytm/common/entity/vipcashback/GoldCoinShareConfig;", "getCached", "resolve", "applyFromReferralDataJson", "", "json", "", "applyFromReferralData", "value", "applyFromStorefrontWidgets", "widgets", "", "Lnet/one97/storefront/modal/sfcommon/View;", "clearForTests", "applyForTests", "config", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GoldCoinShareConfigStore {
    private static GoldCoinShareConfig cached;
    public static final GoldCoinShareConfigStore INSTANCE = new GoldCoinShareConfigStore();
    public static final int $stable = 8;

    private GoldCoinShareConfigStore() {
    }

    public final void applyForTests(GoldCoinShareConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        cached = config;
    }

    public final void applyFromReferralData(Object value) {
        GoldCoinShareConfig goldCoinShareConfigFromReferralData = GoldCoinShareConfig.INSTANCE.fromReferralData(value);
        if (goldCoinShareConfigFromReferralData != null) {
            cached = goldCoinShareConfigFromReferralData;
        }
    }

    public final void applyFromReferralDataJson(String json) {
        GoldCoinShareConfig goldCoinShareConfigFromReferralData = GoldCoinShareConfig.INSTANCE.fromReferralData(json);
        if (goldCoinShareConfigFromReferralData != null) {
            cached = goldCoinShareConfigFromReferralData;
        }
    }

    public final void applyFromStorefrontWidgets(Iterable<? extends View> widgets) {
        GoldCoinShareConfig goldCoinShareConfigFromStorefrontWidgets = GoldCoinShareConfig.INSTANCE.fromStorefrontWidgets(widgets);
        if (goldCoinShareConfigFromStorefrontWidgets != null) {
            cached = goldCoinShareConfigFromStorefrontWidgets;
        }
    }

    public final void clearForTests() {
        cached = null;
    }

    public final GoldCoinShareConfig getCached() {
        return cached;
    }

    public final GoldCoinShareConfig resolve() {
        GoldCoinShareConfig goldCoinShareConfig = cached;
        return goldCoinShareConfig == null ? GoldCoinShareConfig.INSTANCE.m1959default() : goldCoinShareConfig;
    }
}
