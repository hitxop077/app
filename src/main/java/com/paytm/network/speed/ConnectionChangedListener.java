package com.paytm.network.speed;

import kotlin.Metadata;
import xcdch1g.MY3jR;
import xcdch1g.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/paytm/network/speed/ConnectionChangedListener;", "Lxcdch1g/MY3jR$RFQ3AA8;", "<init>", "()V", "Lxcdch1g/RFQ3AA8;", "bandwidthState", "", "bandwidth", "", "onBandwidthStateChange", "(Lxcdch1g/RFQ3AA8;Ljava/lang/Double;)V", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConnectionChangedListener implements MY3jR.RFQ3AA8 {
    @Override // xcdch1g.MY3jR.RFQ3AA8
    public void onBandwidthStateChange(RFQ3AA8 bandwidthState, Double bandwidth) {
        InternetSpeed11.INSTANCE.setBandwidthState(bandwidthState, bandwidth);
    }
}
