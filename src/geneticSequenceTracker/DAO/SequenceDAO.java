/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package geneticSequenceTracker.DAO;

import geneticSequenceTracker.model.Sequence;
import java.sql.SQLException;
import java.util.List;
/**
 *
 * @author HP
 */
public interface SequenceDAO {
    int addSequence(Sequence sequence) throws SQLException,ClassNotFoundException;
    int updateSequence(Sequence sequence) throws SQLException,ClassNotFoundException;
    int deleteSequence(int SequenceId) throws SQLException,ClassNotFoundException;
    Sequence getSequenceById(int sequenceId) throws SQLException,ClassNotFoundException;
    List<Sequence> getAllSequences() throws SQLException,ClassNotFoundException;
    List<Sequence> getSequenceByUserId(int userId) throws SQLException,ClassNotFoundException;
    List<Sequence> search(String query,int ownerid) throws SQLException,ClassNotFoundException;
    List<Sequence> search(String query) throws SQLException, ClassNotFoundException;
}
