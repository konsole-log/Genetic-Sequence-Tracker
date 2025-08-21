/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package geneticSequenceTracker.model;

public class Sequence {

    private int seqId;
    private String sequenceName;
    private String sequence;
    private int sequenceOwner;
    public Sequence(){
        
    }
    public Sequence(int seqId, String sequenceName, String sequence, int sequenceOwner) {
        this.seqId = seqId;
        this.sequenceName = sequenceName;
        this.sequence = sequence;
        this.sequenceOwner = sequenceOwner;
    }

    public Sequence(String sequenceName, String sequence, int sequenceOwner) {
        this.sequenceName = sequenceName;
        this.sequence = sequence;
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

    public int getSequenceOwner() {
        return sequenceOwner;
    }

    public void setSequenceOwner(int sequenceOwner) {
        this.sequenceOwner = sequenceOwner;
    }

    public String getSequence() {
        return sequence;
    }

    public void setSequence(String sequence) {
        this.sequence = sequence;
    }

    @Override
    public String toString() {
        return this.getSeqId()+","+this.getSequenceName()+","+this.getSequence()+"\n";
    }
    public String overallInfo(){
        return this.getSeqId()+","+this.getSequenceName()+","+this.getSequence()+this.getSequenceOwner()+"\n";
    }
}
