package net.one97.paytm.searchv2.utils;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.common.StoreFrontGAHandler;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class HicDZW extends StoreFrontGAHandler {
    public Map njNibPNp = new HashMap(3);
    public yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst vo5p9AUA = yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.LANDING;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends StoreFrontGAHandler {
        @Override // net.one97.storefront.listeners.IClientDataListener
        public String getScreenName() {
            return "/h/search-screen-clpid-13745";
        }

        @Override // net.one97.storefront.listeners.IClientDataListener
        public String getVerticalID() {
            return "Search";
        }
    }

    public final Map dUI84() {
        return this.njNibPNp;
    }

    @Override // net.one97.storefront.common.StoreFrontGAHandler, net.one97.storefront.listeners.IGAHandlerListener
    public void fireImpression(Item item, int i10) {
        StoreFrontGAHandler storeFrontGAHandlerOZ7qYn = oZ7qYn(osx7Pl0E());
        if (storeFrontGAHandlerOZ7qYn != null) {
            storeFrontGAHandlerOZ7qYn.fireImpression(item, i10);
        }
    }

    @Override // net.one97.storefront.listeners.IClientDataListener
    public String getScreenName() {
        return "/h/search-screen-clpid-13745";
    }

    @Override // net.one97.storefront.listeners.IClientDataListener
    public String getVerticalID() {
        return "Search";
    }

    public final void ivfTYNl() {
        Set<String> duplicateIdMap;
        StoreFrontGAHandler storeFrontGAHandlerOZ7qYn = oZ7qYn(yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst.SEARCH);
        if (storeFrontGAHandlerOZ7qYn == null || (duplicateIdMap = storeFrontGAHandlerOZ7qYn.getDuplicateIdMap()) == null) {
            return;
        }
        duplicateIdMap.clear();
    }

    public final StoreFrontGAHandler oZ7qYn(yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst enumC2361AAnYcst) {
        return (StoreFrontGAHandler) dUI84().get(enumC2361AAnYcst);
    }

    @Override // net.one97.storefront.common.StoreFrontGAHandler, net.one97.storefront.listeners.IGAClickListener
    public void onItemClick(Item item, int i10, boolean z10) {
        StoreFrontGAHandler storeFrontGAHandlerOZ7qYn = oZ7qYn(osx7Pl0E());
        if (storeFrontGAHandlerOZ7qYn != null) {
            storeFrontGAHandlerOZ7qYn.onItemClick(item, i10, z10);
        }
    }

    public final yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst osx7Pl0E() {
        return this.vo5p9AUA;
    }

    public final void rjljd6i(yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst page) {
        Intrinsics.checkNotNullParameter(page, "page");
        this.vo5p9AUA = page;
    }

    public final void zPJpxWz(yc.AAnYcst.N1vNRFSd.EnumC2361AAnYcst page) {
        Intrinsics.checkNotNullParameter(page, "page");
        if (this.njNibPNp.get(page) == null) {
            this.njNibPNp.put(page, new MY3jR());
        }
    }
}
