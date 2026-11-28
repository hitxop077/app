package com.paytm.paicommon.provider;

import android.content.Context;
import android.os.Build;
import android.os.RemoteException;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.paytm.paicommon.AXWzg4r;
import com.paytm.paicommon.Jg4Z0Io9;
import com.paytm.paicommon.util.N1vNRFSd;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.Unit;
import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.jvm.internal.Intrinsics;
import p282j6.Bv3FS;
import p282j6.RFQ3AA8;
import p466p6.LNd998w;
import uchv3v.GU39Hcg;
import uchv3v.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class MY3jR {
    public final Context aXYSYCVY;
    public final LNd998w.MY3jR eLbhX59K;
    public final RFQ3AA8 eszJ2B0a;
    public final long ivfTYNl;
    public p466p6.RFQ3AA8 zDWsfFRp;

    public MY3jR(RFQ3AA8 configPreferenceStore, Context context, LNd998w.MY3jR sdkType) {
        Intrinsics.checkNotNullParameter(configPreferenceStore, "configPreferenceStore");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        this.eszJ2B0a = configPreferenceStore;
        this.aXYSYCVY = context;
        this.eLbhX59K = sdkType;
        this.ivfTYNl = TimeUnit.DAYS.toMillis(1L);
    }

    public final p466p6.RFQ3AA8 aXYSYCVY() {
        if (this.zDWsfFRp == null) {
            synchronized (this) {
                try {
                    if (this.zDWsfFRp == null) {
                        p466p6.RFQ3AA8 rfq3aa8Osx7Pl0E = this.eszJ2B0a.osx7Pl0E();
                        if (rfq3aa8Osx7Pl0E == null) {
                            rfq3aa8Osx7Pl0E = new p6.RFQ3AA8.MY3jR().oZ7qYn();
                        }
                        this.zDWsfFRp = rfq3aa8Osx7Pl0E;
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        p466p6.RFQ3AA8 rfq3aa8 = this.zDWsfFRp;
        Intrinsics.checkNotNull(rfq3aa8);
        return rfq3aa8;
    }

    public final synchronized void dUI84(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        osx7Pl0E();
        rjljd6i();
        zPJpxWz(context, this.eLbhX59K);
    }

    public final synchronized void eLbhX59K(String str) {
        aXYSYCVY().pfHToxF(str);
        this.eszJ2B0a.ivfTYNl(str);
    }

    public final synchronized void ivfTYNl() {
        this.eszJ2B0a.zDWsfFRp(aXYSYCVY());
    }

    public final void oZ7qYn(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        eszJ2B0a(context);
    }

    public final void osx7Pl0E() {
        Long lastAppOpenDate;
        aXYSYCVY().cn2fu((aXYSYCVY().getLastAppOpenDate() == null || ((lastAppOpenDate = aXYSYCVY().getLastAppOpenDate()) != null && lastAppOpenDate.longValue() == 0)) ? Long.valueOf(Jg4Z0Io9.eszJ2B0a.eszJ2B0a()) : aXYSYCVY().getLastAppOpenDate());
    }

    public final synchronized void qLLw0g(p466p6.RFQ3AA8 newConfig) {
        try {
            Intrinsics.checkNotNullParameter(newConfig, "newConfig");
            if (newConfig.getBankSignalOnSf() != null) {
                aXYSYCVY().wZvYQ(newConfig.getBankSignalOnSf());
            }
            if (newConfig.getBankSignalOnVertical() != null) {
                aXYSYCVY().akPTh9t(newConfig.getBankSignalOnVertical());
            }
            if (newConfig.getOclSignalOnSf() != null) {
                aXYSYCVY().ax4dV(newConfig.getOclSignalOnSf());
            }
            if (newConfig.getOclSignalOnVertical() != null) {
                aXYSYCVY().asrpyB(newConfig.getOclSignalOnVertical());
            }
            if (newConfig.getBankPushEndPoint() != null) {
                aXYSYCVY().bzHsCEa(newConfig.getBankPushEndPoint());
            }
            if (newConfig.getIsBankPushEnabled() != null) {
                aXYSYCVY().gOqrBax(newConfig.getIsBankPushEnabled());
            }
            List bankVerticalList = newConfig.getBankVerticalList();
            if (bankVerticalList != null && !bankVerticalList.isEmpty()) {
                aXYSYCVY().htsFy(newConfig.getBankVerticalList());
            }
            String bankSignalEndpoint = newConfig.getBankSignalEndpoint();
            if (bankSignalEndpoint != null && bankSignalEndpoint.length() != 0) {
                aXYSYCVY().kOOHmYh(newConfig.getBankSignalEndpoint());
            }
            String bankSignalSecret = newConfig.getBankSignalSecret();
            if (bankSignalSecret != null && bankSignalSecret.length() != 0) {
                aXYSYCVY().oqgjooY(newConfig.getBankSignalSecret());
            }
            String bankPushSecret = newConfig.getBankPushSecret();
            if (bankPushSecret != null && bankPushSecret.length() != 0) {
                aXYSYCVY().jNLC3lHE(newConfig.getBankPushSecret());
            }
            String serverEndPoints = newConfig.getServerEndPoints();
            if (serverEndPoints != null && serverEndPoints.length() != 0) {
                aXYSYCVY().pv6OM(newConfig.getServerEndPoints());
            }
            String serverEndPointFull = newConfig.getServerEndPointFull();
            if (serverEndPointFull != null && serverEndPointFull.length() != 0) {
                aXYSYCVY().sgCXktTD(newConfig.getServerEndPointFull());
            }
            String clientName = newConfig.getClientName();
            if (clientName != null && clientName.length() != 0) {
                aXYSYCVY().baBvqf(newConfig.getClientName());
            }
            String appVersion = newConfig.getAppVersion();
            if (appVersion != null && appVersion.length() != 0) {
                aXYSYCVY().yiLiUsMh(newConfig.getAppVersion());
            }
            String releaseVersion = newConfig.getReleaseVersion();
            if (releaseVersion != null && releaseVersion.length() != 0) {
                aXYSYCVY().pIeOLUO0(newConfig.getReleaseVersion());
            }
            String str = newConfig.getQ7.SFMiYa.KEY_SECRET java.lang.String();
            if (str != null && str.length() != 0) {
                aXYSYCVY().u4hrVG5i(newConfig.getQ7.SFMiYa.KEY_SECRET java.lang.String());
            }
            String secretRequesterID = newConfig.getSecretRequesterID();
            if (secretRequesterID != null && secretRequesterID.length() != 0) {
                aXYSYCVY().aB0u11(newConfig.getSecretRequesterID());
            }
            if (newConfig.getMessageVersion() != null) {
                aXYSYCVY().pGHyP(newConfig.getMessageVersion());
            }
            if (newConfig.getDeviceId() != null) {
                aXYSYCVY().gbFHS2(newConfig.getDeviceId());
            } else if (newConfig.getDeviceId() == null && aXYSYCVY().getDeviceId() == null) {
                aXYSYCVY().gbFHS2(N1vNRFSd.eszJ2B0a.uTIfLNK0(this.aXYSYCVY));
            }
            if (newConfig.getAppLanguage() != null) {
                aXYSYCVY().hOK23P5(newConfig.getAppLanguage());
            }
            if (newConfig.getUploadFrequency() != null) {
                aXYSYCVY().jwHWK(newConfig.getUploadFrequency());
            }
            if (newConfig.getUploadBatchSize() != null) {
                aXYSYCVY().gGesuy64(newConfig.getUploadBatchSize());
            }
            if (newConfig.getIsLocationEnable() != null) {
                aXYSYCVY().e13FQ6(newConfig.getIsLocationEnable());
            }
            if (newConfig.getIsLocationOnForegroundOnly() != null) {
                aXYSYCVY().iQPti(newConfig.getIsLocationOnForegroundOnly());
            }
            if (newConfig.getLocationNightModeStartHour() != null) {
                aXYSYCVY().yRhi0ouT(newConfig.getLocationNightModeStartHour());
            }
            if (newConfig.getLocationNightModeEndHour() != null) {
                aXYSYCVY().ajI4U(newConfig.getLocationNightModeEndHour());
            }
            if (newConfig.getSameLocationThreshold() != null) {
                aXYSYCVY().cNOKsX(newConfig.getSameLocationThreshold());
            }
            if (newConfig.getLocationSchedulingTime() != null) {
                aXYSYCVY().rCZ0V(newConfig.getLocationSchedulingTime());
            }
            if (newConfig.getTimeSyncFrequency() != null) {
                aXYSYCVY().oG3PNj(newConfig.getTimeSyncFrequency());
            }
            if (newConfig.getCustomDimension() != null) {
                aXYSYCVY().oFBLnx7(newConfig.getCustomDimension());
            }
            if (newConfig.getSslPinPairs() != null) {
                aXYSYCVY().rE2D9ww(newConfig.getSslPinPairs());
                AXWzg4r.eszJ2B0a.aXYSYCVY().eszJ2B0a(this.eLbhX59K);
            }
            if (newConfig.getUploadOnPause() != null) {
                aXYSYCVY().r5PETn(newConfig.getUploadOnPause());
            }
            String launchSource = newConfig.getLaunchSource();
            if (launchSource != null && launchSource.length() != 0) {
                aXYSYCVY().qCP0O(newConfig.getLaunchSource());
            }
            Bv3FS.eszJ2B0a.zDWsfFRp(this.eLbhX59K).eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(this.eLbhX59K) + ") PushConfigLog - updateNewConfig() : " + aXYSYCVY(), new Object[0]);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void rjljd6i() {
        if (aXYSYCVY().getOsVersion() == null) {
            aXYSYCVY().k1RnCK1W(Build.VERSION.RELEASE);
        }
        if (aXYSYCVY().getModel() == null) {
            aXYSYCVY().zgyCN88q(Build.MODEL);
        }
        if (aXYSYCVY().getBrand() == null) {
            aXYSYCVY().dhljW(Build.MANUFACTURER);
        }
    }

    public final synchronized void zDWsfFRp() {
        aXYSYCVY().pfHToxF(null);
        this.eszJ2B0a.rjljd6i();
    }

    public final synchronized void zPJpxWz(Context context, LNd998w.MY3jR sdkType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        p466p6.RFQ3AA8 rfq3aa8AXYSYCVY = aXYSYCVY();
        N1vNRFSd n1vNRFSd = N1vNRFSd.eszJ2B0a;
        rfq3aa8AXYSYCVY.supclA(n1vNRFSd.rjljd6i(sdkType));
        aXYSYCVY().pXVfQS(n1vNRFSd.osx7Pl0E(context));
        aXYSYCVY().zlPyDfl(p497q7.LNd998w.z3luKc(context));
    }

    public final void eszJ2B0a(Context context) {
        if (System.currentTimeMillis() - this.eszJ2B0a.q1ORKN() < this.ivfTYNl) {
            aXYSYCVY().rrOpSI(this.eszJ2B0a.aXYSYCVY());
        }
        if (aXYSYCVY().getAdvertisementId() == null) {
            try {
                AdvertisingIdClient.MY3jR mY3jREszJ2B0a = AdvertisingIdClient.eszJ2B0a(context);
                Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a, "getAdvertisingIdInfo(...)");
                if (mY3jREszJ2B0a.eszJ2B0a() != null) {
                    aXYSYCVY().rrOpSI(mY3jREszJ2B0a.eszJ2B0a());
                    this.eszJ2B0a.uTIfLNK0(mY3jREszJ2B0a.eszJ2B0a());
                    this.eszJ2B0a.zPJpxWz();
                }
            } catch (RemoteException e10) {
                Bv3FS.eszJ2B0a.zDWsfFRp(this.eLbhX59K).uTIfLNK0("(" + LNd998w.eszJ2B0a.eLbhX59K(this.eLbhX59K) + ") getAdvertisementId(): " + e10.getLocalizedMessage(), new Object[0]);
            } catch (TimeoutException e11) {
                Bv3FS.eszJ2B0a.zDWsfFRp(this.eLbhX59K).uTIfLNK0("(" + LNd998w.eszJ2B0a.eLbhX59K(this.eLbhX59K) + ") getAdvertisementId(): " + e11.getLocalizedMessage(), new Object[0]);
            } catch (GU39Hcg e12) {
                Bv3FS.eszJ2B0a.zDWsfFRp(this.eLbhX59K).uTIfLNK0("(" + LNd998w.eszJ2B0a.eLbhX59K(this.eLbhX59K) + ") GooglePlayServicesRepairableException " + e12.getLocalizedMessage(), new Object[0]);
            } catch (W7Cnq5 e13) {
                Bv3FS.eszJ2B0a.zDWsfFRp(this.eLbhX59K).uTIfLNK0("(" + LNd998w.eszJ2B0a.eLbhX59K(this.eLbhX59K) + pdEt.zYxyWQFO + e13.getLocalizedMessage(), new Object[0]);
            } catch (Exception e14) {
                Bv3FS.eszJ2B0a.zDWsfFRp(this.eLbhX59K).uTIfLNK0("(" + LNd998w.eszJ2B0a.eLbhX59K(this.eLbhX59K) + ") getAdvertisementId(): " + e14.getLocalizedMessage(), new Object[0]);
            }
            if (aXYSYCVY().getAdvertisementId() == null) {
                aXYSYCVY().rrOpSI(this.eszJ2B0a.aXYSYCVY());
            }
        }
    }
}
