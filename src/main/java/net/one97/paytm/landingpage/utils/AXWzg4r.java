package net.one97.paytm.landingpage.utils;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.chat.ChatInitFragment;
import net.one97.paytm.homepage.fragment.RNKsLmd;
import net.one97.paytm.utils.CPitRVD;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFGsonUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AXWzg4r {
    public static final AXWzg4r eszJ2B0a = new AXWzg4r();

    public static final Pair bsO5Vo(Bundle bundle) {
        return new Pair(Cn.MY3jR.INSTANCE.eszJ2B0a(bundle), "sprint");
    }

    public static final Pair n84TFkA9(Item item, String str, boolean z10, String str2, boolean z11) {
        return new Pair(Ym.RFQ3AA8.INSTANCE.eszJ2B0a(item.getMUrl(), str, z10, str2, z11), "sflanding");
    }

    public static final boolean oZ7qYn(Context context, View view) {
        if (context != null && view != null) {
            try {
                List<Item> items = view.getItems();
                final Item item = items != null ? (Item) CollectionsKt.firstOrNull((List) items) : null;
                String urlType = item != null ? item.getUrlType() : null;
                if (urlType == null) {
                    urlType = "";
                }
                final String string = StringsKt.trim((CharSequence) urlType).toString();
                if (item != null && string.length() != 0) {
                    final Context applicationContext = context.getApplicationContext();
                    net.one97.paytm.homepage.utils.GU39Hcg.eszJ2B0a(new Runnable() { // from class: net.one97.paytm.landingpage.utils.VVpVRy
                        @Override // java.lang.Runnable
                        public final void run() {
                            AXWzg4r.rjljd6i(applicationContext, item, string);
                        }
                    });
                    return true;
                }
                zPJpxWz(context);
                return false;
            } catch (Throwable th2) {
                th2.getMessage();
                zPJpxWz(context);
            }
        }
        return false;
    }

    public static final Pair oyaOvpOs() {
        return new Pair(new ChatInitFragment(), "chat");
    }

    public static final void qLLw0g(Context context) {
        Object objM429constructorimpl;
        AXWzg4r aXWzg4r = eszJ2B0a;
        try {
            Result.Companion companion = Result.INSTANCE;
            Intrinsics.checkNotNull(context);
            aXWzg4r.q1ORKN(context);
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            thM432exceptionOrNullimpl.getMessage();
        }
    }

    public static final void rJCQt16(AtomicReference atomicReference, Context context, CountDownLatch countDownLatch) {
        try {
            AXWzg4r aXWzg4r = eszJ2B0a;
            Intrinsics.checkNotNull(context);
            atomicReference.set(aXWzg4r.jAM6dcNA(context));
            countDownLatch.countDown();
        } catch (Throwable th2) {
            try {
                th2.getMessage();
            } finally {
                countDownLatch.countDown();
            }
        }
    }

    public static final void rjljd6i(Context context, Item item, String str) {
        Object objM429constructorimpl;
        AXWzg4r aXWzg4r = eszJ2B0a;
        try {
            Result.Companion companion = Result.INSTANCE;
            Intrinsics.checkNotNull(context);
            aXWzg4r.yxejkub(context, item);
            item.getMUrl();
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            thM432exceptionOrNullimpl.getMessage();
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026 A[Catch: all -> 0x0118, TryCatch #0 {all -> 0x0118, blocks: (B:5:0x0007, B:8:0x0011, B:11:0x0018, B:15:0x002b, B:18:0x0033, B:26:0x004a, B:29:0x0054, B:31:0x005a, B:34:0x0065, B:36:0x006b, B:38:0x0080, B:40:0x0085, B:44:0x0099, B:46:0x00a9, B:49:0x00b1, B:52:0x00c4, B:54:0x00cc, B:57:0x00d6, B:59:0x00dc, B:61:0x00f1, B:63:0x00f6, B:66:0x0110, B:67:0x0113, B:13:0x0026), top: B:72:0x0007 }] */
    public static final RNKsLmd rtsRj(Context context) {
        if (context == null) {
            return uTIfLNK0();
        }
        try {
            final Item itemMTWLV = eszJ2B0a.mTWLV(context);
            if (itemMTWLV == null) {
                uTIfLNK0();
            } else {
                String urlType = itemMTWLV.getUrlType();
                if (urlType == null) {
                    urlType = "";
                }
                if (StringsKt.trim((CharSequence) urlType).toString().length() == 0) {
                    uTIfLNK0();
                }
            }
            String urlType2 = itemMTWLV != null ? itemMTWLV.getUrlType() : null;
            if (urlType2 != null) {
                int iHashCode = urlType2.hashCode();
                if (iHashCode != -895679974) {
                    if (iHashCode != -77989788) {
                        if (iHashCode == 3052376 && urlType2.equals("chat")) {
                            return new RNKsLmd() { // from class: net.one97.paytm.landingpage.utils.U080F
                                @Override // net.one97.paytm.homepage.fragment.RNKsLmd
                                public final Pair getFragment() {
                                    return AXWzg4r.oyaOvpOs();
                                }
                            };
                        }
                    } else if (urlType2.equals("sflanding")) {
                        if (itemMTWLV.getMUrl() != null) {
                            String mUrl = itemMTWLV.getMUrl();
                            Intrinsics.checkNotNullExpressionValue(mUrl, "getMUrl(...)");
                            if (StringsKt.trim((CharSequence) mUrl).toString().length() == 0) {
                                return uTIfLNK0();
                            }
                        }
                        String queryParameter = Uri.parse(itemMTWLV.getMUrl()).getQueryParameter("title");
                        final String str = queryParameter == null ? "" : queryParameter;
                        String queryParameter2 = Uri.parse(itemMTWLV.getMUrl()).getQueryParameter("backbtn");
                        final boolean z10 = queryParameter2 != null ? Boolean.parseBoolean(queryParameter2) : true;
                        String queryParameter3 = Uri.parse(itemMTWLV.getMUrl()).getQueryParameter("vertical");
                        if (queryParameter3 == null) {
                            queryParameter3 = "generic_storefront";
                        }
                        final String str2 = queryParameter3;
                        final boolean z11 = true;
                        return new RNKsLmd() { // from class: net.one97.paytm.landingpage.utils.VI3TfJlk
                            @Override // net.one97.paytm.homepage.fragment.RNKsLmd
                            public final Pair getFragment() {
                                return AXWzg4r.n84TFkA9(itemMTWLV, str, z10, str2, z11);
                            }
                        };
                    }
                } else if (urlType2.equals("sprint")) {
                    if (itemMTWLV.getMUrl() != null) {
                        String mUrl2 = itemMTWLV.getMUrl();
                        Intrinsics.checkNotNullExpressionValue(mUrl2, "getMUrl(...)");
                        if (StringsKt.trim((CharSequence) mUrl2).toString().length() == 0) {
                            return uTIfLNK0();
                        }
                    }
                    final Bundle bundle = new Bundle();
                    bundle.putString("sprint_deeplink", itemMTWLV.getMUrl());
                    itemMTWLV.getMUrl();
                    return new RNKsLmd() { // from class: net.one97.paytm.landingpage.utils.Gyx10a
                        @Override // net.one97.paytm.homepage.fragment.RNKsLmd
                        public final Pair getFragment() {
                            return AXWzg4r.bsO5Vo(bundle);
                        }
                    };
                }
            }
            if (itemMTWLV != null) {
                itemMTWLV.getUrlType();
            }
            return uTIfLNK0();
        } catch (Throwable th2) {
            th2.getMessage();
            return uTIfLNK0();
        }
    }

    public static final RNKsLmd uTIfLNK0() {
        return new RNKsLmd() { // from class: net.one97.paytm.landingpage.utils.O5Z56VT6
            @Override // net.one97.paytm.homepage.fragment.RNKsLmd
            public final Pair getFragment() {
                return AXWzg4r.uYRSwDm();
            }
        };
    }

    public static final Pair uYRSwDm() {
        return new Pair(new ChatInitFragment(), "chat");
    }

    public static final void zPJpxWz(Context context) {
        if (context == null) {
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        net.one97.paytm.homepage.utils.GU39Hcg.eszJ2B0a(new Runnable() { // from class: net.one97.paytm.landingpage.utils.SFMiYa
            @Override // java.lang.Runnable
            public final void run() {
                AXWzg4r.qLLw0g(applicationContext);
            }
        });
    }

    public final Item jAM6dcNA(Context context) {
        Object objM429constructorimpl;
        String strSMxPLer = C6.AAnYcst.sMxPLer(CPitRVD.eszJ2B0a.eszJ2B0a(context), "home_chat_tab_override_item", "", false, 4, null);
        if (strSMxPLer == null) {
            strSMxPLer = "";
        }
        String string = StringsKt.trim((CharSequence) strSMxPLer).toString();
        if (string.length() == 0) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl((Item) SFGsonUtils.INSTANCE.getPojoFromJsonWithoutCoroutine(string, Item.class, true));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            thM432exceptionOrNullimpl.getMessage();
        }
        return (Item) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
    }

    public final Item mTWLV(Context context) throws InterruptedException {
        final Context applicationContext = context.getApplicationContext();
        final AtomicReference atomicReference = new AtomicReference();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        net.one97.paytm.homepage.utils.GU39Hcg.eszJ2B0a(new Runnable() { // from class: net.one97.paytm.landingpage.utils.NUIvmoc
            @Override // java.lang.Runnable
            public final void run() {
                AXWzg4r.rJCQt16(atomicReference, applicationContext, countDownLatch);
            }
        });
        countDownLatch.await(2000L, TimeUnit.MILLISECONDS);
        Item item = (Item) atomicReference.get();
        if (item != null) {
            String urlType = item.getUrlType();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("cache HIT urlType=");
            sb2.append(urlType);
        }
        return item;
    }

    public final void q1ORKN(Context context) {
        CPitRVD.eszJ2B0a.eszJ2B0a(context).wtGiK9b("home_chat_tab_override_item", "", false);
    }

    public final void yxejkub(Context context, Item item) {
        CPitRVD.eszJ2B0a.eszJ2B0a(context).wtGiK9b("home_chat_tab_override_item", SFGsonUtils.INSTANCE.toJson(item, true), false);
    }
}
