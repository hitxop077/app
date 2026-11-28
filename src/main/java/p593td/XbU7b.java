package p593td;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.fragmented.H5Tab;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.phoenix.containerBuilder.LNd998w;
import net.one97.paytm.phoenix.data.PhoenixRetryModel;
import net.one97.paytm.phoenix.fragmented.Db8eU7XV;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import net.one97.paytm.phoenix.util.UjGBKKw;
import net.one97.paytm.phoenix.util.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class XbU7b extends izbzua8.MY3jR {
    public final List i2VlO;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Qi.MY3jR {
        @Override // Qi.MY3jR
        public void eszJ2B0a(PhoenixRetryModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            YcaGN.eszJ2B0a.eszJ2B0a("SMARTPHOENIX", "onRetryButtonClicked : " + model.getErrorCode() + "   " + model.getErrorMessage() + "  " + model.getPhoenixErrorType() + "  " + model.getFailingUrl());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Qi.AAnYcst {
        public final /* synthetic */ int eszJ2B0a;

        public MY3jR(int i10) {
            this.eszJ2B0a = i10;
        }

        @Override // Qi.AAnYcst
        public void aXYSYCVY() {
            YcaGN.eszJ2B0a.eszJ2B0a("SMARTPHOENIX", "popWindow in fragment called: " + this.eszJ2B0a);
        }

        @Override // Qi.AAnYcst
        public void eszJ2B0a(PhoenixRetryModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            YcaGN.eszJ2B0a.eszJ2B0a("SMARTPHOENIX", "onErrorScreenBackPress: " + model);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Qi.RFQ3AA8 {
        @Override // Qi.RFQ3AA8
        public void eszJ2B0a(Ji.AAnYcst webViewPageState) {
            Intrinsics.checkNotNullParameter(webViewPageState, "webViewPageState");
            YcaGN.eszJ2B0a.eszJ2B0a("SMARTPHOENIX", "onPageStateChanged : " + webViewPageState);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XbU7b(List pagesList, FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(pagesList, "pagesList");
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.i2VlO = pagesList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.i2VlO.size();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004f  */
    /* JADX WARN: Code duplicated, block: B:16:0x005b  */
    /* JADX WARN: Code duplicated, block: B:19:0x0076  */
    /* JADX WARN: Code duplicated, block: B:21:0x0084  */
    /* JADX WARN: Code duplicated, block: B:23:0x0089  */
    /* JADX WARN: Code duplicated, block: B:24:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x008f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0094  */
    @Override // izbzua8.MY3jR
    public Fragment qLLw0g(int i10) throws Exception {
        UjGBKKw ujGBKKwEszJ2B0a;
        boolean zN84TFkA9;
        boolean zN84TFkA10;
        LNd998w lNd998w;
        H5Tab h5Tab = (H5Tab) this.i2VlO.get(i10);
        LNd998w lNd998w2 = null;
        if (i10 == 0) {
            String strRjljd6i = PaytmPhoenixCommonUtil.eszJ2B0a.rjljd6i(h5Tab.getUrl());
            lNd998w2 = strRjljd6i != null ? new LNd998w(new net.one97.paytm.phoenix.containerBuilder.AAnYcst.C1825AAnYcst(h5Tab.getUrl(), strRjljd6i), null, 2, null) : null;
            ujGBKKwEszJ2B0a = UjGBKKw.uYRSwDm.eszJ2B0a(h5Tab.getUrl());
            if (ujGBKKwEszJ2B0a != null) {
                zN84TFkA9 = ujGBKKwEszJ2B0a.n84TFkA9("onDemandPageLoad", true);
                zN84TFkA10 = ujGBKKwEszJ2B0a.n84TFkA9("deferredLayoutInflation", true);
                if (lNd998w2 != null) {
                    lNd998w2.eImdmIyv(zN84TFkA9);
                }
                if (lNd998w2 != null) {
                    lNd998w2.c1pvtY(zN84TFkA10);
                }
            } else {
                if (lNd998w2 != null) {
                    lNd998w2.eImdmIyv(true);
                }
                if (lNd998w2 != null) {
                    lNd998w2.c1pvtY(true);
                }
            }
        } else if (i10 == 1) {
            String strRjljd6i2 = PaytmPhoenixCommonUtil.eszJ2B0a.rjljd6i(h5Tab.getUrl());
            if (strRjljd6i2 != null) {
                lNd998w = new LNd998w(new net.one97.paytm.phoenix.containerBuilder.AAnYcst.C1825AAnYcst(h5Tab.getUrl(), strRjljd6i2), null, 2, null);
                lNd998w2 = lNd998w;
            }
        } else if (i10 == 2) {
            lNd998w = new LNd998w(new net.one97.paytm.phoenix.containerBuilder.AAnYcst.MY3jR(h5Tab.getAid(), h5Tab.getUrl()), null, 2, null);
            lNd998w.rJCQt16(h5Tab.getUrl());
            lNd998w.eImdmIyv(true);
            lNd998w2 = lNd998w;
        } else if (i10 == 3) {
            String strRjljd6i3 = PaytmPhoenixCommonUtil.eszJ2B0a.rjljd6i(h5Tab.getUrl());
            if (strRjljd6i3 != null) {
            }
            ujGBKKwEszJ2B0a = UjGBKKw.uYRSwDm.eszJ2B0a(h5Tab.getUrl());
            if (ujGBKKwEszJ2B0a != null) {
                zN84TFkA9 = ujGBKKwEszJ2B0a.n84TFkA9("onDemandPageLoad", true);
                zN84TFkA10 = ujGBKKwEszJ2B0a.n84TFkA9("deferredLayoutInflation", true);
                if (lNd998w2 != null) {
                    lNd998w2.eImdmIyv(zN84TFkA9);
                }
                if (lNd998w2 != null) {
                    lNd998w2.c1pvtY(zN84TFkA10);
                }
            } else {
                if (lNd998w2 != null) {
                    lNd998w2.eImdmIyv(true);
                }
                if (lNd998w2 != null) {
                    lNd998w2.c1pvtY(true);
                }
            }
        }
        if (lNd998w2 != null) {
            boolean zMK94T = GTMLoader.pGHyP().mK94T("isCallBackEnabled", false);
            YcaGN.eszJ2B0a.eszJ2B0a("SMARTPHOENIX", "isCallBackEnabled value: " + zMK94T);
            if (zMK94T) {
                lNd998w2.yxejkub(new MY3jR(i10));
                lNd998w2.jAM6dcNA(new AAnYcst());
            }
            lNd998w2.oyaOvpOs(new RFQ3AA8());
            Db8eU7XV db8eU7XVEszJ2B0a = net.one97.paytm.deeplink.UjGBKKw.qLLw0g().q1ORKN().eszJ2B0a(lNd998w2);
            if (db8eU7XVEszJ2B0a != null) {
                return db8eU7XVEszJ2B0a;
            }
        }
        throw new Exception("Vertical to handle this : could not create fragment");
    }
}
