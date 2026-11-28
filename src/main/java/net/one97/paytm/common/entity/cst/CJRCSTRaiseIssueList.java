package net.one97.paytm.common.entity.cst;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRCSTRaiseIssueList extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("raiseIssueList")
    private List<CJRCSTRaiseIssue> raiseIssueList;

    public boolean containsMetaData() {
        List<CJRCSTRaiseIssue> list = this.raiseIssueList;
        if (list == null) {
            return false;
        }
        for (CJRCSTRaiseIssue cJRCSTRaiseIssue : list) {
            if (cJRCSTRaiseIssue != null && cJRCSTRaiseIssue.getType() != null && "metadata".equalsIgnoreCase(cJRCSTRaiseIssue.getType())) {
                return true;
            }
        }
        return false;
    }

    public List<CJRCSTRaiseIssue> getCTATypeObjects() {
        ArrayList arrayList = new ArrayList();
        List<CJRCSTRaiseIssue> list = this.raiseIssueList;
        if (list != null) {
            for (CJRCSTRaiseIssue cJRCSTRaiseIssue : list) {
                if (cJRCSTRaiseIssue != null && "cta".equalsIgnoreCase(cJRCSTRaiseIssue.getType())) {
                    arrayList.add(cJRCSTRaiseIssue);
                }
            }
        }
        return arrayList;
    }

    public ArrayList<CJRCSTRaiseIssue> getIssueTypeObjects() {
        ArrayList<CJRCSTRaiseIssue> arrayList = new ArrayList<>();
        List<CJRCSTRaiseIssue> list = this.raiseIssueList;
        if (list != null) {
            for (CJRCSTRaiseIssue cJRCSTRaiseIssue : list) {
                if (cJRCSTRaiseIssue != null && SFMiYa.CST_ISSUE_TYPE.equalsIgnoreCase(cJRCSTRaiseIssue.getType())) {
                    arrayList.add(cJRCSTRaiseIssue);
                }
            }
        }
        return arrayList;
    }

    public CJRCSTRaiseIssue getMessageTypeObject() {
        List<CJRCSTRaiseIssue> list = this.raiseIssueList;
        if (list == null) {
            return null;
        }
        for (CJRCSTRaiseIssue cJRCSTRaiseIssue : list) {
            if (cJRCSTRaiseIssue != null && "message".equalsIgnoreCase(cJRCSTRaiseIssue.getType())) {
                return cJRCSTRaiseIssue;
            }
        }
        return null;
    }

    public ArrayList<CSTAttributes> getMetaData() {
        List<CJRCSTRaiseIssue> list = this.raiseIssueList;
        if (list == null) {
            return null;
        }
        for (CJRCSTRaiseIssue cJRCSTRaiseIssue : list) {
            if (cJRCSTRaiseIssue != null && cJRCSTRaiseIssue.getType() != null && "metadata".equalsIgnoreCase(cJRCSTRaiseIssue.getType())) {
                return cJRCSTRaiseIssue.getNode().getAttributes();
            }
        }
        return null;
    }

    public CJRCSTRaiseIssue getPathList() {
        List<CJRCSTRaiseIssue> list = this.raiseIssueList;
        CJRCSTRaiseIssue cJRCSTRaiseIssue = null;
        if (list != null) {
            for (CJRCSTRaiseIssue cJRCSTRaiseIssue2 : list) {
                if (cJRCSTRaiseIssue2 != null && cJRCSTRaiseIssue2.getType() != null && "bypass".equalsIgnoreCase(cJRCSTRaiseIssue2.getType()) && cJRCSTRaiseIssue2.getPath() != null && cJRCSTRaiseIssue2.getPath().size() > 0) {
                    cJRCSTRaiseIssue = cJRCSTRaiseIssue2;
                }
            }
        }
        return cJRCSTRaiseIssue;
    }

    public List<CJRCSTRaiseIssue> getRaiseIssueList() {
        return this.raiseIssueList;
    }

    public boolean isContainingCTA() {
        List<CJRCSTRaiseIssue> list = this.raiseIssueList;
        if (list == null) {
            return false;
        }
        for (CJRCSTRaiseIssue cJRCSTRaiseIssue : list) {
            if (cJRCSTRaiseIssue != null && "cta".equalsIgnoreCase(cJRCSTRaiseIssue.getType())) {
                return true;
            }
        }
        return false;
    }

    public boolean isContainingIssues() {
        List<CJRCSTRaiseIssue> list = this.raiseIssueList;
        if (list == null) {
            return false;
        }
        for (CJRCSTRaiseIssue cJRCSTRaiseIssue : list) {
            if (cJRCSTRaiseIssue != null && SFMiYa.CST_ISSUE_TYPE.equalsIgnoreCase(cJRCSTRaiseIssue.getType())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String str, Gson gson) throws Exception {
        CJRCSTRaiseIssue[] cJRCSTRaiseIssueArr = (CJRCSTRaiseIssue[]) gson.fromJson(str, CJRCSTRaiseIssue[].class);
        CJRCSTRaiseIssueList cJRCSTRaiseIssueList = new CJRCSTRaiseIssueList();
        cJRCSTRaiseIssueList.setRaiseIssueList(new ArrayList(Arrays.asList(cJRCSTRaiseIssueArr)));
        return cJRCSTRaiseIssueList;
    }

    public void setRaiseIssueList(List<CJRCSTRaiseIssue> list) {
        this.raiseIssueList = list;
    }
}
