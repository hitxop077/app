package com.paytmbank.networkmodule;

import java.net.InetSocketAddress;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Dns;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class GU39Hcg {
    public static final Lazy eszJ2B0a = LazyKt.lazy(new Function0() { // from class: com.paytmbank.networkmodule.W7Cnq5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return GU39Hcg.eszJ2B0a();
        }
    });
    public static final ArrayList aXYSYCVY = new ArrayList();

    public static void aXYSYCVY(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            String host = new URI(url).getHost();
            ArrayList arrayList = aXYSYCVY;
            Intrinsics.checkNotNull(host);
            arrayList.add(host);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static boolean eLbhX59K(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            return aXYSYCVY.contains(new URI(url).getHost());
        } catch (Exception e10) {
            e10.getMessage();
            return false;
        }
    }

    public static final Dns eszJ2B0a() {
        List listListOf;
        Logger logger = EY5bX.aXYSYCVY;
        I1KGSb0S ipMode = I1KGSb0S.SYSTEM;
        p269io.netty.channel.nio.LNd998w eventLoopGroup = new p269io.netty.channel.nio.LNd998w();
        Intrinsics.checkNotNullParameter(ipMode, "ipMode");
        Intrinsics.checkNotNullParameter(eventLoopGroup, "eventLoopGroup");
        Intrinsics.checkNotNullParameter("1.1.1.1", "dnsServers");
        if (Intrinsics.areEqual("1.1.1.1", "8.8.8.8")) {
            listListOf = CollectionsKt.listOf((Object[]) new InetSocketAddress[]{new InetSocketAddress("8.8.8.8", 53), new InetSocketAddress("8.8.4.4", 53)});
        } else if (Intrinsics.areEqual("1.1.1.1", "1.1.1.1")) {
            listListOf = CollectionsKt.listOf((Object[]) new InetSocketAddress[]{new InetSocketAddress("1.1.1.1", 53), new InetSocketAddress("1.0.0.1", 53)});
        } else {
            List listSplit$default = StringsKt.split$default((CharSequence) "1.1.1.1", new String[]{","}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it2 = listSplit$default.iterator();
            while (it2.hasNext()) {
                arrayList.add(new InetSocketAddress((String) it2.next(), 53));
            }
            listListOf = arrayList;
        }
        return new EY5bX(eventLoopGroup, null, listListOf);
    }
}
