package net.one97.storefront.view.viewholder;

import kotlin.Metadata;
import kotlin.text.StringsKt;
import net.one97.storefront.modal.sfcommon.ItemCTA;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\b\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\t"}, d2 = {"Lnet/one97/storefront/view/viewholder/SmartIconTickerCtaRules;", "", "<init>", "()V", "hasTextCta", "", "cta", "Lnet/one97/storefront/modal/sfcommon/ItemCTA;", "hasImageOnlyCta", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartIconTickerCtaRules {
    public static final int $stable = 0;
    public static final SmartIconTickerCtaRules INSTANCE = new SmartIconTickerCtaRules();

    private SmartIconTickerCtaRules() {
    }

    public final boolean hasImageOnlyCta(ItemCTA cta) {
        if (hasTextCta(cta)) {
            return false;
        }
        String imageUrl = cta != null ? cta.getImageUrl() : null;
        return !(imageUrl == null || StringsKt.isBlank(imageUrl));
    }

    public final boolean hasTextCta(ItemCTA cta) {
        String label = cta != null ? cta.getLabel() : null;
        return !(label == null || StringsKt.isBlank(label));
    }
}
