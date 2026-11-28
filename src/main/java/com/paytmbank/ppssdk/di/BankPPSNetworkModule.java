package com.paytmbank.ppssdk.di;

import M8.AAnYcst;
import M8.DVE5E;
import M8.HhNhs;
import M8.KpPYc30;
import android.content.Context;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.PBCommonNetworkCallBuilder;
import com.paytmbank.ppssdk.util.BankMTPpsConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/paytmbank/ppssdk/di/BankPPSNetworkModule;", "", "<init>", "()V", "Landroid/content/Context;", "appContext", "LM8/DVE5E;", "providePpsRepository", "(Landroid/content/Context;)LM8/DVE5E;", "Lcom/paytmbank/networkmodule/PBCommonNetworkCallBuilder;", "provideRequestCommonNetworkCallBuilder", "()Lcom/paytmbank/networkmodule/PBCommonNetworkCallBuilder;", "LM8/HhNhs;", "provideUserRegisteredOnWhatsAppUseCase", "(Landroid/content/Context;)LM8/HhNhs;", "LM8/KpPYc30;", "provideDownloadFileUseCase", "(Landroid/content/Context;)LM8/KpPYc30;", "bankMTPpsRepository", "LM8/DVE5E;", "bankPPSUserRegisteredOnWhatsAppUseCase", "LM8/HhNhs;", "bankPPSDownloadFileUseCase", "LM8/KpPYc30;", "cjrCommonNetworkCallBuilder", "Lcom/paytmbank/networkmodule/PBCommonNetworkCallBuilder;", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankPPSNetworkModule {
    private static volatile DVE5E bankMTPpsRepository;
    private static volatile KpPYc30 bankPPSDownloadFileUseCase;
    private static volatile HhNhs bankPPSUserRegisteredOnWhatsAppUseCase;
    private static volatile PBCommonNetworkCallBuilder cjrCommonNetworkCallBuilder;
    public static final BankPPSNetworkModule INSTANCE = new BankPPSNetworkModule();
    public static final int $stable = 8;

    private BankPPSNetworkModule() {
    }

    private final DVE5E providePpsRepository(Context appContext) {
        if (bankMTPpsRepository == null) {
            synchronized (AAnYcst.class) {
                try {
                    if (bankMTPpsRepository == null) {
                        bankMTPpsRepository = new AAnYcst(appContext);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        DVE5E dve5e = bankMTPpsRepository;
        Intrinsics.checkNotNull(dve5e);
        return dve5e;
    }

    public final KpPYc30 provideDownloadFileUseCase(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (bankPPSDownloadFileUseCase == null) {
            synchronized (KpPYc30.class) {
                try {
                    if (bankPPSDownloadFileUseCase == null) {
                        bankPPSDownloadFileUseCase = new KpPYc30(INSTANCE.providePpsRepository(appContext));
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        KpPYc30 kpPYc30 = bankPPSDownloadFileUseCase;
        Intrinsics.checkNotNull(kpPYc30);
        return kpPYc30;
    }

    public final PBCommonNetworkCallBuilder provideRequestCommonNetworkCallBuilder() {
        if (cjrCommonNetworkCallBuilder == null) {
            synchronized (PBCommonNetworkCallBuilder.class) {
                try {
                    if (cjrCommonNetworkCallBuilder == null) {
                        cjrCommonNetworkCallBuilder = new PBCommonNetworkCallBuilder().setType(PBCommonNetworkCall.MethodType.GET).setVerticalId(PBCommonNetworkCall.VerticalId.PB_POST_PAYMENT).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT).setScreenName(BankMTPpsConstants.BANK_PPS_HAWK_PPS_SCREEN);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        PBCommonNetworkCallBuilder pBCommonNetworkCallBuilder = cjrCommonNetworkCallBuilder;
        Intrinsics.checkNotNull(pBCommonNetworkCallBuilder);
        return pBCommonNetworkCallBuilder;
    }

    public final HhNhs provideUserRegisteredOnWhatsAppUseCase(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (bankPPSUserRegisteredOnWhatsAppUseCase == null) {
            synchronized (HhNhs.class) {
                try {
                    if (bankPPSUserRegisteredOnWhatsAppUseCase == null) {
                        bankPPSUserRegisteredOnWhatsAppUseCase = new HhNhs(INSTANCE.providePpsRepository(appContext));
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        HhNhs hhNhs = bankPPSUserRegisteredOnWhatsAppUseCase;
        Intrinsics.checkNotNull(hhNhs);
        return hhNhs;
    }
}
