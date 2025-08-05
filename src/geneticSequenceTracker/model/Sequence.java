/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package geneticSequenceTracker.model;

public class Sequence {
    private int seqId;
    private String sequenceName;
    private String sequenceOwner;

    public Sequence(int seqId, String sequenceName, String sequenceOwner) {
        this.seqId = seqId;
        this.sequenceName = sequenceName;
        this.sequenceOwner = sequenceOwner;
    }

    public Sequence(String sequenceName, String sequenceOwner) {
        this.sequenceName = sequenceName;
        this.sequenceOwner = sequenceOwner;
    }

    public int getSeqId() {
        return seqId;
    }

    public void setSeqId(int seqId) {
        this.seqId = seqId;
    }

    public String getSequenceName() {
        return sequenceName;
    }

    public void setSequenceName(String sequenceName) {
        this.sequenceName = sequenceName;
    }

    public String getSequenceOwner() {
        return sequenceOwner;
    }

    public void setSequenceOwner(String sequenceOwner) {
        this.sequenceOwner = sequenceOwner;
    }

    @Override
    public String toString() {
        return "Sequence{" + "seqId=" + seqId + ", sequenceName=" + sequenceName + ", sequenceOwner=" + sequenceOwner + '}';
    }
    
    
    
}
