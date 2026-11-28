package org.slf4j.helpers;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class SFMiYa implements ku.MY3jR {
    public volatile boolean eszJ2B0a = false;
    public final Map aXYSYCVY = new ConcurrentHashMap();
    public final LinkedBlockingQueue eLbhX59K = new LinkedBlockingQueue();

    public void aXYSYCVY() {
        this.aXYSYCVY.clear();
        this.eLbhX59K.clear();
    }

    public LinkedBlockingQueue eLbhX59K() {
        return this.eLbhX59K;
    }

    @Override // ku.MY3jR
    public synchronized ku.RFQ3AA8 eszJ2B0a(String str) {
        VVpVRy vVpVRy;
        vVpVRy = (VVpVRy) this.aXYSYCVY.get(str);
        if (vVpVRy == null) {
            vVpVRy = new VVpVRy(str, this.eLbhX59K, this.eszJ2B0a);
            this.aXYSYCVY.put(str, vVpVRy);
        }
        return vVpVRy;
    }

    public void ivfTYNl() {
        this.eszJ2B0a = true;
    }

    public List zDWsfFRp() {
        return new ArrayList(this.aXYSYCVY.values());
    }
}
