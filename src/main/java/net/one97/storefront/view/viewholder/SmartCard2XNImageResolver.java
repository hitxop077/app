package net.one97.storefront.view.viewholder;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import net.one97.storefront.common.StringUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\n"}, d2 = {"Lnet/one97/storefront/view/viewholder/SmartCard2XNImageResolver;", "", "<init>", "()V", "resolve", "Lkotlin/Pair;", "", "bgColor", p497q7.SFMiYa.KEY_CONTACT_IMAGEURL, "altImageUrl", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartCard2XNImageResolver {
    public static final int $stable = 0;
    public static final SmartCard2XNImageResolver INSTANCE = new SmartCard2XNImageResolver();

    private SmartCard2XNImageResolver() {
    }

    @JvmStatic
    public static final Pair<String, String> resolve(String bgColor, String imageUrl, String altImageUrl) {
        if (imageUrl == null) {
            imageUrl = "";
        }
        if (altImageUrl == null) {
            altImageUrl = "";
        }
        return !StringUtils.isEmpty(bgColor) ? new Pair<>(imageUrl, "") : new Pair<>(imageUrl, altImageUrl);
    }
}
