package net.one97.paytm.homepage.helper;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.common.SFArtifact;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class N1vNRFSd {
    public int aXYSYCVY;
    public ItX6BnZf eszJ2B0a;
    public ArrayList eLbhX59K = new ArrayList();
    public LinkedBlockingQueue zDWsfFRp = new LinkedBlockingQueue();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[LNd998w.values().length];
            try {
                iArr[LNd998w.INITIATE_HOME_NETWORK_TRACE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LNd998w.CANCEL_HOME_NETWORK_TRACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LNd998w.INIT_HOME_API_CALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LNd998w.INIT_HOME_PRE_WARMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LNd998w.ADD_ATTRIBUTE_NETWORK_TRACE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
        }
    }

    public final void aXYSYCVY() {
        this.eszJ2B0a = null;
        this.zDWsfFRp.clear();
    }

    public final void eLbhX59K(RFQ3AA8 task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (zDWsfFRp(task)) {
            int i10 = MY3jR.eszJ2B0a[task.eszJ2B0a().ordinal()];
            if (i10 == 1) {
                ItX6BnZf itX6BnZf = this.eszJ2B0a;
                if (itX6BnZf != null) {
                    itX6BnZf.oyaOvpOs();
                    return;
                }
                return;
            }
            if (i10 == 2) {
                ItX6BnZf itX6BnZf2 = this.eszJ2B0a;
                if (itX6BnZf2 != null) {
                    itX6BnZf2.dUI84();
                    return;
                }
                return;
            }
            if (i10 == 3) {
                String str = (String) ArraysKt.firstOrNull(task.aXYSYCVY());
                ItX6BnZf itX6BnZf3 = this.eszJ2B0a;
                if (itX6BnZf3 != null) {
                    Context context = SFArtifact.getInstance().getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    itX6BnZf3.rJCQt16(context, str);
                    return;
                }
                return;
            }
            if (i10 == 4) {
                ItX6BnZf itX6BnZf4 = this.eszJ2B0a;
                if (itX6BnZf4 != null) {
                    itX6BnZf4.rtsRj();
                    return;
                }
                return;
            }
            if (i10 != 5) {
                return;
            }
            Object orNull = ArraysKt.getOrNull(task.aXYSYCVY(), 0);
            String str2 = orNull instanceof String ? (String) orNull : null;
            Object orNull2 = ArraysKt.getOrNull(task.aXYSYCVY(), 1);
            String str3 = orNull2 instanceof String ? (String) orNull2 : null;
            ItX6BnZf itX6BnZf5 = this.eszJ2B0a;
            if (itX6BnZf5 != null) {
                itX6BnZf5.zDWsfFRp(str2, str3);
            }
        }
    }

    public final synchronized void eszJ2B0a(RFQ3AA8 task) {
        ItX6BnZf itX6BnZf;
        try {
            Intrinsics.checkNotNullParameter(task, "task");
            try {
                if (this.eszJ2B0a != null) {
                    eLbhX59K(task);
                } else if (task.eszJ2B0a() == LNd998w.BEGIN_PROCESSING) {
                    if ((task.aXYSYCVY().length == 0) || !(task.aXYSYCVY()[0] instanceof ItX6BnZf)) {
                        itX6BnZf = null;
                    } else {
                        Object obj = task.aXYSYCVY()[0];
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type net.one97.paytm.homepage.helper.SFHomeHelper");
                        itX6BnZf = (ItX6BnZf) obj;
                    }
                    this.eszJ2B0a = itX6BnZf;
                    int size = this.zDWsfFRp.size();
                    int size2 = this.aXYSYCVY;
                    if (size > size2) {
                        this.eLbhX59K.clear();
                        ArrayList arrayList = this.eLbhX59K;
                        LinkedBlockingQueue linkedBlockingQueue = this.zDWsfFRp;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(linkedBlockingQueue, 10));
                        Iterator it2 = linkedBlockingQueue.iterator();
                        while (it2.hasNext()) {
                            String lowerCase = ((RFQ3AA8) it2.next()).eszJ2B0a().name().toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            arrayList2.add(lowerCase);
                        }
                        arrayList.addAll(arrayList2);
                        size2 = this.zDWsfFRp.size();
                    }
                    this.aXYSYCVY = size2;
                    while (!this.zDWsfFRp.isEmpty()) {
                        RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.zDWsfFRp.poll();
                        if (rfq3aa8 != null) {
                            eLbhX59K(rfq3aa8);
                        }
                    }
                } else {
                    this.zDWsfFRp.offer(task);
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final boolean zDWsfFRp(RFQ3AA8 rfq3aa8) {
        rfq3aa8.eszJ2B0a();
        LNd998w lNd998w = LNd998w.BEGIN_PROCESSING;
        return true;
    }
}
