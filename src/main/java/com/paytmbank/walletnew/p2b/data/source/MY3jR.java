package com.paytmbank.walletnew.p2b.data.source;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.DbVfpSJ;
import com.paytmbank.walletnew.GNtmR;
import com.paytmbank.walletnew.LuF0Mbnr;
import com.paytmbank.walletnew.RVm1H;
import com.paytmbank.walletnew.SSyfW;
import com.paytmbank.walletnew.YiSkVdr;
import com.paytmbank.walletnew.coreModel.PBRechargePayment;
import com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener;
import com.paytmbank.walletnew.utilitycommon.P2bListenerProvider;
import com.paytmbank.walletnew.utilitycommon.i;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.beneficiaryModels.BeneficiaryEntity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR implements SendMoneyToBankDataSource {
    public static final int dUI84;
    public static final long ivfTYNl;
    public static MY3jR osx7Pl0E;
    public static final C1292MY3jR zDWsfFRp = new C1292MY3jR(null);
    public int aXYSYCVY;
    public long eLbhX59K;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements PBNetworkCommonApiListener {
        public final /* synthetic */ SendMoneyToBankDataSource.IJRPaytmBankDataCallback njNibPNp;

        public AAnYcst(SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback) {
            this.njNibPNp = iJRPaytmBankDataCallback;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback = this.njNibPNp;
            if (iJRPaytmBankDataCallback != null) {
                iJRPaytmBankDataCallback.onError(pBNetworkCustomError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback = this.njNibPNp;
            if (iJRPaytmBankDataCallback != null) {
                iJRPaytmBankDataCallback.onSuccess(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS implements PBNetworkCommonApiListener {
        public final /* synthetic */ SendMoneyToBankDataSource.IJRPaytmBankDataCallback njNibPNp;

        public Bv3FS(SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback) {
            this.njNibPNp = iJRPaytmBankDataCallback;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback = this.njNibPNp;
            if (iJRPaytmBankDataCallback != null) {
                iJRPaytmBankDataCallback.onError(pBNetworkCustomError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback = this.njNibPNp;
            if (iJRPaytmBankDataCallback != null) {
                iJRPaytmBankDataCallback.onSuccess(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements PBNetworkCommonApiListener {
        public final /* synthetic */ SendMoneyToBankDataSource.IJRPaytmBankDataCallback njNibPNp;

        public GU39Hcg(SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback) {
            this.njNibPNp = iJRPaytmBankDataCallback;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback = this.njNibPNp;
            if (iJRPaytmBankDataCallback != null) {
                iJRPaytmBankDataCallback.onError(pBNetworkCustomError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback = this.njNibPNp;
            if (iJRPaytmBankDataCallback != null) {
                iJRPaytmBankDataCallback.onSuccess(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a implements PBNetworkCommonApiListener {
        public final /* synthetic */ SendMoneyToBankDataSource.IJRPaytmBankDataCallback njNibPNp;

        public Gyx10a(SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback) {
            this.njNibPNp = iJRPaytmBankDataCallback;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback = this.njNibPNp;
            if (iJRPaytmBankDataCallback != null) {
                iJRPaytmBankDataCallback.onError(pBNetworkCustomError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback = this.njNibPNp;
            if (iJRPaytmBankDataCallback != null) {
                iJRPaytmBankDataCallback.onSuccess(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements PBNetworkCommonApiListener {
        public final /* synthetic */ SendMoneyToBankDataSource.IJRPaytmBankDataCallback njNibPNp;

        public HicDZW(SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback) {
            this.njNibPNp = iJRPaytmBankDataCallback;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback = this.njNibPNp;
            if (iJRPaytmBankDataCallback != null) {
                iJRPaytmBankDataCallback.onError(pBNetworkCustomError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback = this.njNibPNp;
            if (iJRPaytmBankDataCallback != null) {
                iJRPaytmBankDataCallback.onSuccess(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH implements PBNetworkCommonApiListener {
        public final /* synthetic */ SendMoneyToBankDataSource.IJRPaytmBankDataCallback njNibPNp;

        public JQAVH(SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback) {
            this.njNibPNp = iJRPaytmBankDataCallback;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback = this.njNibPNp;
            if (iJRPaytmBankDataCallback != null) {
                iJRPaytmBankDataCallback.onError(pBNetworkCustomError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback = this.njNibPNp;
            if (iJRPaytmBankDataCallback != null) {
                iJRPaytmBankDataCallback.onSuccess(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements PBNetworkCommonApiListener {
        public final /* synthetic */ SendMoneyToBankDataSource.IJRPaytmBankDataCallback njNibPNp;

        public LNd998w(SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback) {
            this.njNibPNp = iJRPaytmBankDataCallback;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback = this.njNibPNp;
            if (iJRPaytmBankDataCallback != null) {
                iJRPaytmBankDataCallback.onError(pBNetworkCustomError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback = this.njNibPNp;
            if (iJRPaytmBankDataCallback != null) {
                iJRPaytmBankDataCallback.onSuccess(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI implements PBNetworkCommonApiListener {
        public final /* synthetic */ SendMoneyToBankDataSource.IJRPaytmBankDataCallback njNibPNp;

        public Lx1jI(SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback) {
            this.njNibPNp = iJRPaytmBankDataCallback;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback = this.njNibPNp;
            if (iJRPaytmBankDataCallback != null) {
                iJRPaytmBankDataCallback.onError(pBNetworkCustomError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback = this.njNibPNp;
            if (iJRPaytmBankDataCallback != null) {
                iJRPaytmBankDataCallback.onSuccess(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: renamed from: com.paytmbank.walletnew.p2b.data.source.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1292MY3jR {
        public /* synthetic */ C1292MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized MY3jR eszJ2B0a(Context context) {
            try {
                Intrinsics.checkNotNullParameter(context, "context");
                if (MY3jR.osx7Pl0E == null) {
                    MY3jR.osx7Pl0E = new MY3jR(context, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return MY3jR.osx7Pl0E;
        }

        public C1292MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements PBNetworkCommonApiListener {
        public final /* synthetic */ SendMoneyToBankDataSource.IJRPaytmBankDataCallback njNibPNp;

        public N1vNRFSd(SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback) {
            this.njNibPNp = iJRPaytmBankDataCallback;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback = this.njNibPNp;
            if (iJRPaytmBankDataCallback != null) {
                iJRPaytmBankDataCallback.onError(pBNetworkCustomError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback = this.njNibPNp;
            if (iJRPaytmBankDataCallback != null) {
                iJRPaytmBankDataCallback.onSuccess(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc implements PBNetworkCommonApiListener {
        public final /* synthetic */ SendMoneyToBankDataSource.IJRPaytmBankDataCallback njNibPNp;

        public NUIvmoc(SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback) {
            this.njNibPNp = iJRPaytmBankDataCallback;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback = this.njNibPNp;
            if (iJRPaytmBankDataCallback != null) {
                iJRPaytmBankDataCallback.onError(pBNetworkCustomError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback = this.njNibPNp;
            if (iJRPaytmBankDataCallback != null) {
                iJRPaytmBankDataCallback.onSuccess(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements PBNetworkCommonApiListener {
        public final /* synthetic */ SendMoneyToBankDataSource.IJRPaytmBankDataCallback njNibPNp;

        public RFQ3AA8(SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback) {
            this.njNibPNp = iJRPaytmBankDataCallback;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback = this.njNibPNp;
            if (iJRPaytmBankDataCallback != null) {
                iJRPaytmBankDataCallback.onError(pBNetworkCustomError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback = this.njNibPNp;
            if (iJRPaytmBankDataCallback != null) {
                iJRPaytmBankDataCallback.onSuccess(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa implements PBNetworkCommonApiListener {
        public final /* synthetic */ SendMoneyToBankDataSource.IJRPaytmBankDataCallback njNibPNp;

        public SFMiYa(SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback) {
            this.njNibPNp = iJRPaytmBankDataCallback;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback = this.njNibPNp;
            if (iJRPaytmBankDataCallback != null) {
                iJRPaytmBankDataCallback.onError(pBNetworkCustomError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback = this.njNibPNp;
            if (iJRPaytmBankDataCallback != null) {
                iJRPaytmBankDataCallback.onSuccess(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F implements PBNetworkCommonApiListener {
        public final /* synthetic */ SendMoneyToBankDataSource.IJRPaytmBankDataCallback njNibPNp;

        public U080F(SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback) {
            this.njNibPNp = iJRPaytmBankDataCallback;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback = this.njNibPNp;
            if (iJRPaytmBankDataCallback != null) {
                iJRPaytmBankDataCallback.onError(pBNetworkCustomError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback = this.njNibPNp;
            if (iJRPaytmBankDataCallback != null) {
                iJRPaytmBankDataCallback.onSuccess(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk implements PBNetworkCommonApiListener {
        public final /* synthetic */ SendMoneyToBankDataSource.IJRPaytmBankDataCallback njNibPNp;

        public VI3TfJlk(SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback) {
            this.njNibPNp = iJRPaytmBankDataCallback;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback = this.njNibPNp;
            if (iJRPaytmBankDataCallback != null) {
                iJRPaytmBankDataCallback.onError(pBNetworkCustomError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback = this.njNibPNp;
            if (iJRPaytmBankDataCallback != null) {
                iJRPaytmBankDataCallback.onSuccess(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy implements PBNetworkCommonApiListener {
        public final /* synthetic */ SendMoneyToBankDataSource.IJRPaytmBankDataCallback njNibPNp;

        public VVpVRy(SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback) {
            this.njNibPNp = iJRPaytmBankDataCallback;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback = this.njNibPNp;
            if (iJRPaytmBankDataCallback != null) {
                iJRPaytmBankDataCallback.onError(pBNetworkCustomError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback = this.njNibPNp;
            if (iJRPaytmBankDataCallback != null) {
                iJRPaytmBankDataCallback.onSuccess(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements PBNetworkCommonApiListener {
        public final /* synthetic */ SendMoneyToBankDataSource.IJRPaytmBankDataCallback njNibPNp;

        public W7Cnq5(SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback) {
            this.njNibPNp = iJRPaytmBankDataCallback;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback = this.njNibPNp;
            if (iJRPaytmBankDataCallback != null) {
                iJRPaytmBankDataCallback.onError(pBNetworkCustomError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback = this.njNibPNp;
            if (iJRPaytmBankDataCallback != null) {
                iJRPaytmBankDataCallback.onSuccess(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements PBNetworkCommonApiListener {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ SendMoneyToBankDataSource.IJRPaytmBankDataCallback vo5p9AUA;
        public final /* synthetic */ String xINpNt2d;
        public final /* synthetic */ String zYD7SXW6;

        public XbU7b(SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback, String str, String str2, String str3) {
            this.vo5p9AUA = iJRPaytmBankDataCallback;
            this.gmzPK = str;
            this.zYD7SXW6 = str2;
            this.xINpNt2d = str3;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            if (MY3jR.this.oZ7qYn()) {
                MY3jR.this.zDWsfFRp(this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.vo5p9AUA);
                return;
            }
            MY3jR.this.rjljd6i();
            SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback = this.vo5p9AUA;
            if (iJRPaytmBankDataCallback != null) {
                iJRPaytmBankDataCallback.onError(pBNetworkCustomError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel response) {
            Intrinsics.checkNotNullParameter(response, "response");
            if (!(response instanceof LuF0Mbnr)) {
                if (MY3jR.this.oZ7qYn()) {
                    MY3jR.this.zDWsfFRp(this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.vo5p9AUA);
                    return;
                }
                MY3jR.this.rjljd6i();
                SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback = this.vo5p9AUA;
                if (iJRPaytmBankDataCallback != null) {
                    iJRPaytmBankDataCallback.onError(null);
                    return;
                }
                return;
            }
            LuF0Mbnr luF0Mbnr = (LuF0Mbnr) response;
            if (TextUtils.isEmpty(luF0Mbnr.b()) || !StringsKt.equals(luF0Mbnr.b(), "SUCCESS", true) || luF0Mbnr.a() == null || luF0Mbnr.a().getTxnList().size() <= 0) {
                if (!TextUtils.isEmpty(luF0Mbnr.b()) && StringsKt.equals(luF0Mbnr.b(), "FAILURE", true)) {
                    MY3jR.this.rjljd6i();
                    SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback2 = this.vo5p9AUA;
                    if (iJRPaytmBankDataCallback2 != null) {
                        iJRPaytmBankDataCallback2.onSuccess(response);
                        return;
                    }
                    return;
                }
                if (MY3jR.this.oZ7qYn()) {
                    MY3jR.this.zDWsfFRp(this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.vo5p9AUA);
                    return;
                }
                MY3jR.this.rjljd6i();
                SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback3 = this.vo5p9AUA;
                if (iJRPaytmBankDataCallback3 != null) {
                    iJRPaytmBankDataCallback3.onSuccess(response);
                    return;
                }
                return;
            }
            net.one97.paytm.P2B.RFQ3AA8 rfq3aa8 = luF0Mbnr.a().getTxnList().get(0);
            Intrinsics.checkNotNullExpressionValue(rfq3aa8, "get(...)");
            net.one97.paytm.P2B.RFQ3AA8 rfq3aa9 = rfq3aa8;
            if (!TextUtils.isEmpty(rfq3aa9.getMessage())) {
                String P2b_NON_PENDING_STATUS_LIST = DbVfpSJ.jdF33N;
                Intrinsics.checkNotNullExpressionValue(P2b_NON_PENDING_STATUS_LIST, "P2b_NON_PENDING_STATUS_LIST");
                String message = rfq3aa9.getMessage();
                Intrinsics.checkNotNullExpressionValue(message, "getMessage(...)");
                if (StringsKt.contains$default((CharSequence) P2b_NON_PENDING_STATUS_LIST, (CharSequence) message, false, 2, (Object) null)) {
                    MY3jR.this.rjljd6i();
                    SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback4 = this.vo5p9AUA;
                    if (iJRPaytmBankDataCallback4 != null) {
                        iJRPaytmBankDataCallback4.onSuccess(response);
                        return;
                    }
                    return;
                }
            }
            MY3jR.this.zDWsfFRp(this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.vo5p9AUA);
        }
    }

    static {
        P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
        ivfTYNl = companion.getP2bInteractionListener().getIntFromGtm("w2bPostPayPollingDuration", 5) * 1000;
        dUI84 = companion.getP2bInteractionListener().getIntFromGtm("w2bPostPayMaxPollingCount", 9);
    }

    public /* synthetic */ MY3jR(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    public static final void dUI84(MY3jR mY3jR, String str, String str2, String str3, SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback) {
        mY3jR.checkTransactionStatus(str, str2, str3, iJRPaytmBankDataCallback);
    }

    @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource
    public void addBeneficiary(String str, String str2, String str3, String str4, boolean z10, SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback, String str5) {
        Context context = this.eszJ2B0a;
        if (context == null) {
            return;
        }
        i iVar = i.eszJ2B0a;
        if (str == null) {
            str = "";
        }
        iVar.uYRSwDm(context, str, str2 == null ? "" : str2, str3 == null ? "" : str3, str4 == null ? "" : str4, z10, new AAnYcst(iJRPaytmBankDataCallback), str5);
    }

    @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource
    public void callNotificationApi(String str, String str2, SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback) {
        i.eszJ2B0a.oZ7qYn(this.eszJ2B0a, str, str2, new RFQ3AA8(iJRPaytmBankDataCallback));
    }

    @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource
    public void callRemoveUDL(String str, SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback) {
        Context context = this.eszJ2B0a;
        if (context == null) {
            return;
        }
        i.eszJ2B0a.ivfTYNl(context, str, new LNd998w(iJRPaytmBankDataCallback));
    }

    @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource
    public void callWalletLimitApi(SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback, String str, String str2, double d10, double d11, String str3) {
        Context context = this.eszJ2B0a;
        if (context == null) {
            return;
        }
        i.eszJ2B0a.dUI84(context, str, str2, d10, d11, str3, new N1vNRFSd(iJRPaytmBankDataCallback));
    }

    @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource
    public void cancelRequestsWithTag(String str) {
        i.eszJ2B0a.zDWsfFRp(this.eszJ2B0a, str);
    }

    @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource
    public void checkTransactionStatus(String str, String str2, String str3, SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback) {
        Context context = this.eszJ2B0a;
        if (context == null) {
            return;
        }
        this.aXYSYCVY++;
        i.eszJ2B0a.rjljd6i(context, str, str2, str3, new XbU7b(iJRPaytmBankDataCallback, str, str2, str3));
    }

    @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource
    public void editBeneficiary(BeneficiaryEntity beneficiaryEntity, boolean z10, SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback, String str) {
        i.eszJ2B0a.mTWLV(this.eszJ2B0a, beneficiaryEntity, z10, new W7Cnq5(iJRPaytmBankDataCallback), str);
    }

    @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource
    public void fetchPaymentOptions(SendMoneyToBankDataSource.PaymentOptionsCallBack paymentOptionsCallBack, PBRechargePayment pBRechargePayment, String str) {
        IP2bInteractionListener p2bInteractionListener = P2bListenerProvider.INSTANCE.getP2bInteractionListener();
        Context context = this.eszJ2B0a;
        Intrinsics.checkNotNull(context);
        p2bInteractionListener.callFetchPay(context.getApplicationContext(), pBRechargePayment, paymentOptionsCallBack);
    }

    @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource
    public void fetchV4BeneficiaryList(SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback, String str) {
        Context context = this.eszJ2B0a;
        if (context == null) {
            return;
        }
        i.eszJ2B0a.eLbhX59K(context, new GU39Hcg(iJRPaytmBankDataCallback), str);
    }

    @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource
    public void fetchWalletBalance(SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback, SendMoneyToBankDataSource.MY3jR mY3jR, String str) {
        Context context = this.eszJ2B0a;
        if (context == null) {
            return;
        }
        if (p497q7.Lx1jI.eGN7m5(context)) {
            i.eszJ2B0a.rJCQt16(this.eszJ2B0a, new HicDZW(iJRPaytmBankDataCallback), str);
        } else {
            Intrinsics.checkNotNull(mY3jR);
            mY3jR.a();
        }
    }

    @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource
    public void getBankNameFromIfsc(SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback, String str, String str2) {
        String bankSSOToken = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getBankSSOToken();
        if ((bankSSOToken != null ? com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken) : null) == null) {
            return;
        }
        i.eszJ2B0a.jAM6dcNA(this.eszJ2B0a, str, new JQAVH(iJRPaytmBankDataCallback), str2);
    }

    @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource
    public void getBeneficiaryList(SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback, SendMoneyToBankDataSource.MY3jR mY3jR, String str) {
        Context context = this.eszJ2B0a;
        if (context == null) {
            return;
        }
        if (p497q7.Lx1jI.eGN7m5(context)) {
            i.eszJ2B0a.sMxPLer(this.eszJ2B0a, new Lx1jI(iJRPaytmBankDataCallback), str);
        } else {
            Intrinsics.checkNotNull(mY3jR);
            mY3jR.a();
        }
    }

    @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource
    public void getBeneficiaryListCombined(SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback, String str) {
        i.eszJ2B0a.n84TFkA9(this.eszJ2B0a, new Bv3FS(iJRPaytmBankDataCallback), str);
    }

    @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource
    public void getComission(SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback, String str, String str2, String str3, boolean z10, String str4) {
        Context context = this.eszJ2B0a;
        if (context == null) {
            return;
        }
        i.eszJ2B0a.zPJpxWz(context, str, str2, str3, new VVpVRy(iJRPaytmBankDataCallback), str4, z10);
    }

    @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource
    public void getOrderDetails(String str, SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback, String str2) {
        try {
            eLbhX59K(P2bListenerProvider.INSTANCE.getP2bInteractionListener().getOrderDetailUrl() + str, iJRPaytmBankDataCallback, str2);
        } catch (Exception unused) {
        }
    }

    @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource
    public void getP2bCashBackData(Context context, PBNetworkCommonApiListener pBNetworkCommonApiListener, String str) {
        try {
            P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
            String stringfromGTM = companion.getP2bInteractionListener().getStringfromGTM("offerTagP2b", "Wallet To Bank Transfer Offers");
            String stringfromGTM2 = companion.getP2bInteractionListener().getStringfromGTM("p2b_cashback_url", "");
            if (stringfromGTM2 != null && URLUtil.isValidUrl(stringfromGTM2)) {
                String string = Uri.parse(p497q7.Lx1jI.aXYSYCVY(context, stringfromGTM2) + SSyfW.eszJ2B0a.eLbhX59K()).buildUpon().appendQueryParameter("offer_tag", stringfromGTM).build().toString();
                HashMap map = new HashMap();
                map.put("sso_token", p497q7.VVpVRy.zDWsfFRp(context));
                map.put("Accept-Encoding", "gzip");
                map.put("Content-Type", "application/json");
                PBCommonNetworkCall pBCommonNetworkCallBuild = new GNtmR().eszJ2B0a(pBNetworkCommonApiListener).setContext(context).setVerticalId(PBCommonNetworkCall.VerticalId.PB_WALLET).setType(PBCommonNetworkCall.MethodType.GET).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT).setScreenName("BankWallet-SendMoneyToBank").setRequestHeaders(map).setUrl(string).setModel(new YiSkVdr()).setRetryCount(0).build();
                Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
                pBCommonNetworkCallBuild.setTag(str);
                pBCommonNetworkCallBuild.performNetworkRequest();
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource
    public void getStoreFrontbannerData(String str, Context context, PBNetworkCommonApiListener pBNetworkCommonApiListener, String str2) {
        try {
            String str3 = p497q7.Lx1jI.aXYSYCVY(context, str) + SSyfW.eszJ2B0a.eLbhX59K();
            HashMap map = new HashMap();
            map.put("Accept-Encoding", "gzip");
            map.put("Content-Type", "application/json");
            PBCommonNetworkCall pBCommonNetworkCallBuild = new GNtmR().eszJ2B0a(pBNetworkCommonApiListener).setContext(context).setVerticalId(PBCommonNetworkCall.VerticalId.PB_WALLET).setType(PBCommonNetworkCall.MethodType.POST).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT).setScreenName("BankWallet-SendMoneyToBankHelper").setRequestHeaders(map).setUrl(str3).setModel(new RVm1H()).setRetryCount(0).build();
            Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
            pBCommonNetworkCallBuild.setTag(str2);
            pBCommonNetworkCallBuild.performNetworkRequest();
        } catch (Exception unused) {
        }
    }

    @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource
    public void getTransactionDetails(SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        i.eszJ2B0a.osx7Pl0E(this.eszJ2B0a, str, new SFMiYa(iJRPaytmBankDataCallback), str2);
    }

    public final boolean oZ7qYn() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.eLbhX59K;
        int i10 = dUI84;
        return jCurrentTimeMillis <= ((long) i10) * ivfTYNl && this.aXYSYCVY < i10;
    }

    @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource
    public void resendTransactionOtp(Context context, String str, String str2, String str3, SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback) {
        Context context2 = this.eszJ2B0a;
        if (context2 == null) {
            return;
        }
        i.eszJ2B0a.bsO5Vo(context2, str, str2, str3, new U080F(iJRPaytmBankDataCallback));
    }

    @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource
    public void resetPollingTimerCountAndStartTime() {
        this.eLbhX59K = System.currentTimeMillis();
        this.aXYSYCVY = 0;
    }

    public final void rjljd6i() {
        resetPollingTimerCountAndStartTime();
    }

    @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource
    public void validateAddBeneficiary(String str, String str2, SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback, String str3) {
        Context context = this.eszJ2B0a;
        if (context == null) {
            return;
        }
        i.eszJ2B0a.c1pvtY(context, str, str2, str3, new VI3TfJlk(iJRPaytmBankDataCallback));
    }

    @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource
    public void validateIfscCode(SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback, String str, String str2) {
        if (this.eszJ2B0a == null) {
            return;
        }
        String bankSSOToken = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getBankSSOToken();
        if ((bankSSOToken != null ? com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken) : null) == null) {
            return;
        }
        i.eszJ2B0a.jAM6dcNA(this.eszJ2B0a, str, new Gyx10a(iJRPaytmBankDataCallback), str2);
    }

    @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource
    public void validateRemoveUDL(String str, String str2, String str3, SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback) {
        Context context = this.eszJ2B0a;
        if (context == null) {
            return;
        }
        i.eszJ2B0a.eImdmIyv(context, str, str2, str3, new NUIvmoc(iJRPaytmBankDataCallback));
    }

    public final void zDWsfFRp(final String str, final String str2, final String str3, final SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback) {
        if (oZ7qYn()) {
            try {
                new Handler().postDelayed(new Runnable() { // from class: X8.MY3jR
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.paytmbank.walletnew.p2b.data.source.MY3jR.dUI84(this.njNibPNp, str, str2, str3, iJRPaytmBankDataCallback);
                    }
                }, ivfTYNl);
            } catch (NumberFormatException unused) {
                Unit unit = Unit.INSTANCE;
            }
        } else {
            PBNetworkCustomError pBNetworkCustomError = new PBNetworkCustomError();
            pBNetworkCustomError.setAlertMessage("Max tries exceeded");
            if (iJRPaytmBankDataCallback != null) {
                iJRPaytmBankDataCallback.onError(pBNetworkCustomError);
            }
            rjljd6i();
        }
    }

    public MY3jR(Context context) {
        this.eszJ2B0a = context;
    }

    @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource
    public void destroy() {
    }

    public final void eLbhX59K(String str, SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback, String str2) {
    }

    @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource
    public void getWalletLimits(SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback, double d10, double d11, String str) {
    }

    @Override // com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource
    public void postCheckout(double d10, String str, String str2, String str3, SendMoneyToBankDataSource.IJRPaytmBankDataCallback iJRPaytmBankDataCallback, String str4) {
    }
}
