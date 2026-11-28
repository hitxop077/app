package Ga;

import Ia.PGzD6265;
import java.net.UnknownHostException;
import java.util.Arrays;
import p269io.netty.util.internal.XR9Xco;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class XbU7b extends HicDZW {
    public XbU7b(Ia.VVpVRy vVpVRy) {
        super(vVpVRy);
    }

    @Override // Ga.VVpVRy
    public void doResolve(String str, PGzD6265 pGzD6265) {
        try {
            pGzD6265.eImdmIyv(XR9Xco.eszJ2B0a(str));
        } catch (UnknownHostException e10) {
            pGzD6265.oZ7qYn(e10);
        }
    }

    @Override // Ga.VVpVRy
    public void doResolveAll(String str, PGzD6265 pGzD6265) {
        try {
            pGzD6265.eImdmIyv(Arrays.asList(XR9Xco.eLbhX59K(str)));
        } catch (UnknownHostException e10) {
            pGzD6265.oZ7qYn(e10);
        }
    }
}
