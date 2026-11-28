package net.one97.paytm.common.entity.shopping;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRUrlUtmData {
    private String utmCampaign;
    private String utmContent;
    private String utmMedium;
    private String utmTerm;
    private Queue<String> utmSource = new LinkedList();
    private boolean fromPush = false;

    private String convertListToString(Queue<String> queue) {
        StringBuilder sb2 = new StringBuilder("");
        Iterator<String> it2 = queue.iterator();
        while (it2.hasNext()) {
            sb2.append(it2.next());
            sb2.append(";");
        }
        if (sb2.length() > 0) {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        return sb2.toString();
    }

    public void addToUtmSource(String str) {
        this.utmSource.add(str);
        if (this.utmSource.size() > 5) {
            this.utmSource.remove();
        }
    }

    public String getUtmCampaign() {
        return this.utmCampaign;
    }

    public String getUtmContent() {
        return this.utmContent;
    }

    public String getUtmMedium() {
        return this.utmMedium;
    }

    public String getUtmSource() {
        return convertListToString(this.utmSource);
    }

    public String getUtmTerm() {
        return this.utmTerm;
    }

    public boolean isFromPush() {
        return this.fromPush;
    }

    public void setFromPush(boolean z10) {
        this.fromPush = z10;
    }

    public void setUtmCampaign(String str) {
        this.utmCampaign = str;
    }

    public void setUtmContent(String str) {
        this.utmContent = str;
    }

    public void setUtmMedium(String str) {
        this.utmMedium = str;
    }

    public void setUtmTerm(String str) {
        this.utmTerm = str;
    }
}
