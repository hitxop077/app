package com.paytm.network.speed;

import androidx.lifecycle.AfGFIA;
import com.paytm.network.NetworkState;
import com.paytm.network.utils.NetworkModule;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import net.one97.paytm.scanner.database.PaytmDbTables$EventLogColumns;
import p021ai.protectt.app.security.attestation.RkpDetection;
import xcdch1g.LNd998w;
import xcdch1g.MY3jR;
import xcdch1g.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\u0003J\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u0003J\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010\u0018\u001a\u00020\t2\u0014\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!\u0018\u00010 2\u0006\u0010#\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010$R\u001a\u0010%\u001a\u00020!8\u0006X\u0086D¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00100\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u0010\u0011\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u00102R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00106\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u001d\u00109\u001a\b\u0012\u0004\u0012\u00020\u0006088\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<¨\u0006="}, d2 = {"Lcom/paytm/network/speed/InternetSpeed11;", "", "<init>", "()V", "Lxcdch1g/RFQ3AA8;", "quality", "Lcom/paytm/network/NetworkState;", "QualityToState", "(Lxcdch1g/RFQ3AA8;)Lcom/paytm/network/NetworkState;", "", "registerConnectionChangedListener", "unregisterConnectionChangedListener", "startSampling", "stopSampling", "", "getCurrentBandwidth", "()Ljava/lang/Double;", "bandwidthState", "bandwidth", "setBandwidthState", "(Lxcdch1g/RFQ3AA8;Ljava/lang/Double;)V", "", "bytes", PaytmDbTables$EventLogColumns.COLUMN_TIME, "addSample", "(JJ)V", "", "poor", "moderate", "good", "setDefaultConnectionRange", "(III)V", "", "", "headers", "responseTime", "(Ljava/util/Map;J)V", RkpDetection.RKP_TAG, "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "Lxcdch1g/MY3jR$RFQ3AA8;", "connectionChangedListener", "Lxcdch1g/MY3jR$RFQ3AA8;", "Lxcdch1g/LNd998w;", "mDeviceBandwidthSampler", "Lxcdch1g/LNd998w;", "Lxcdch1g/MY3jR;", "mConnectionClassManager", "Lxcdch1g/MY3jR;", "Lcom/paytm/network/NetworkState;", "", "isDefaultConnectionRange", "Z", "speed", "Ljava/lang/Double;", "Landroidx/lifecycle/AfGFIA;", "NETWORK_STATE", "Landroidx/lifecycle/AfGFIA;", "getNETWORK_STATE", "()Landroidx/lifecycle/AfGFIA;", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InternetSpeed11 {
    private static MY3jR.RFQ3AA8 connectionChangedListener;
    private static MY3jR mConnectionClassManager;
    public static final InternetSpeed11 INSTANCE = new InternetSpeed11();
    private static final String TAG = "InternetSpeed11";
    private static NetworkState bandwidthState = NetworkState.UNDEFINED;
    private static boolean isDefaultConnectionRange = true;
    private static Double speed = Double.valueOf(-1.0d);
    private static final AfGFIA NETWORK_STATE = new AfGFIA();
    private static LNd998w mDeviceBandwidthSampler = LNd998w.aXYSYCVY();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RFQ3AA8.values().length];
            try {
                iArr[RFQ3AA8.NO_NETWORK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RFQ3AA8.UNKNOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RFQ3AA8.POOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RFQ3AA8.MODERATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RFQ3AA8.GOOD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RFQ3AA8.EXCELLENT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        MY3jR mY3jRZDWsfFRp = MY3jR.zDWsfFRp();
        mConnectionClassManager = mY3jRZDWsfFRp;
        Objects.toString(mDeviceBandwidthSampler);
        Objects.toString(mY3jRZDWsfFRp);
    }

    private InternetSpeed11() {
    }

    private final NetworkState QualityToState(RFQ3AA8 quality) {
        switch (quality == null ? -1 : WhenMappings.$EnumSwitchMapping$0[quality.ordinal()]) {
            case -1:
            case 2:
                return NetworkState.UNDEFINED;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                return NetworkState.NO_INTERNET;
            case 3:
                return NetworkState.POOR;
            case 4:
                return NetworkState.MODERATE;
            case 5:
                return NetworkState.GOOD;
            case 6:
                return NetworkState.EXCELLENT;
        }
    }

    public final void addSample(long bytes, long time) {
        LNd998w lNd998w = mDeviceBandwidthSampler;
        if (lNd998w != null) {
            lNd998w.eszJ2B0a(bytes, time);
        }
    }

    public final Double getCurrentBandwidth() {
        return speed;
    }

    public final AfGFIA getNETWORK_STATE() {
        return NETWORK_STATE;
    }

    public final String getTAG() {
        return TAG;
    }

    public final void registerConnectionChangedListener() {
        ConnectionChangedListener connectionChangedListener2 = new ConnectionChangedListener();
        connectionChangedListener = connectionChangedListener2;
        MY3jR mY3jR = mConnectionClassManager;
        if (mY3jR != null) {
            mY3jR.dUI84(connectionChangedListener2);
        }
        Objects.toString(connectionChangedListener);
    }

    public final void setBandwidthState(RFQ3AA8 bandwidthState2, Double bandwidth) {
        NetworkState networkStateQualityToState = QualityToState(bandwidthState2);
        bandwidthState = networkStateQualityToState;
        speed = bandwidth;
        NETWORK_STATE.postValue(networkStateQualityToState);
        Objects.toString(bandwidthState2);
    }

    public final void setDefaultConnectionRange(int poor, int moderate, int good) {
        MY3jR.rjljd6i(poor, moderate, good);
    }

    public final void unregisterConnectionChangedListener() {
        MY3jR mY3jR = mConnectionClassManager;
        if (mY3jR != null) {
            mY3jR.oZ7qYn(connectionChangedListener);
        }
    }

    public final void addSample(Map<String, String> headers, long responseTime) {
        String str;
        String str2;
        if (connectionChangedListener != null) {
            String str3 = null;
            if (headers != null) {
                try {
                    str = headers.get("x-server-response-time");
                } catch (Exception unused) {
                    return;
                }
            } else {
                str = null;
            }
            if (headers != null && (str2 = headers.get("Content-Length")) != null) {
                str3 = str2;
            } else if (headers != null) {
                str3 = headers.get("content-length");
            }
            if (NetworkModule.getSpeedForAll() && str3 != null) {
                addSample(Long.parseLong(str3), responseTime);
            } else {
                if (str == null || str3 == null) {
                    return;
                }
                addSample(Long.parseLong(str3), responseTime - Long.parseLong(str));
            }
        }
    }

    public final void startSampling() {
    }

    public final void stopSampling() {
    }
}
