/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package geneticSequenceTracker.DAOImpl;

import geneticSequenceTracker.DAO.SequenceDAO;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import static geneticSequenceTracker.connection.ConnectionFactory.getConnection;
import geneticSequenceTracker.model.Sequence;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author HP
 */
public class SequenceDAOImpl implements SequenceDAO {

    String query;
    PreparedStatement prepareStatement;

    @Override
    public List<Sequence> getAllSequences() throws SQLException, ClassNotFoundException {
        List<Sequence> sequences = new ArrayList<>();
        query = "select * from sequences";
        prepareStatement = getConnection().prepareStatement(query);
        ResultSet resultSet = prepareStatement.executeQuery();
        while (resultSet.next()) {
            Sequence sequence = new Sequence();
            sequence.setSeqId(resultSet.getInt("id"));
            sequence.setSequenceName(resultSet.getString("name"));
            sequence.setSequence(resultSet.getString("sequence"));
            sequence.setSequenceOwner(resultSet.getInt("owner_id"));
            sequences.add(sequence);
        }
        return sequences;
    }

    @Override
    public int addSequence(Sequence sequence) throws SQLException, ClassNotFoundException {
        query = "insert into sequences(name,sequence,owner_id) values(?,?,?)";
        prepareStatement = getConnection().prepareStatement(query);
        prepareStatement.setString(1, sequence.getSequenceName());
        prepareStatement.setString(2, sequence.getSequence());
        prepareStatement.setInt(3, sequence.getSequenceOwner());
        return prepareStatement.executeUpdate();
    }

    @Override
    public int updateSequence(Sequence sequence) throws SQLException, ClassNotFoundException {
        query = "update sequences set name=?,sequence=? where id=?";
        PreparedStatement prepareStatement = getConnection().prepareStatement(query);
        prepareStatement.setString(1, sequence.getSequenceName());
        prepareStatement.setString(2, sequence.getSequence());
        prepareStatement.setInt(3, sequence.getSeqId());
        return prepareStatement.executeUpdate();
    }

    @Override
    public int deleteSequence(int sequenceId) throws SQLException, ClassNotFoundException {
        query = "DELETE FROM sequences WHERE id=?";
        prepareStatement = getConnection().prepareStatement(query);
        prepareStatement.setInt(1, sequenceId);
        return prepareStatement.executeUpdate();
    }

    @Override
    public Sequence getSequenceById(int sequenceId) throws SQLException, ClassNotFoundException {
        query = "SELECT * FROM sequences WHERE id=?";
        prepareStatement = getConnection().prepareStatement(query);
        prepareStatement.setInt(1, sequenceId);
        ResultSet resultSet = prepareStatement.executeQuery();

        if (resultSet.next()) {
            Sequence sequence = new Sequence();
            sequence.setSeqId(resultSet.getInt("id"));
            sequence.setSequenceName(resultSet.getString("name"));
            sequence.setSequence(resultSet.getString("sequence"));
            sequence.setSequenceOwner(resultSet.getInt("owner_id"));
            return sequence;
        }
        return null;
    }

    @Override
    public List<Sequence> getSequenceByUserId(int userId) throws SQLException, ClassNotFoundException {
        List<Sequence> sequenceForGivenUserid = new ArrayList<>();
        query = "select * from sequences where owner_id=?";
        prepareStatement = getConnection().prepareStatement(query);
        prepareStatement.setInt(1, userId);
        ResultSet resultset = prepareStatement.executeQuery();
        while (resultset.next()) {
            Sequence sequence = new Sequence();
            sequence.setSeqId(resultset.getInt("id"));
            sequence.setSequenceName(resultset.getString("name"));
            sequence.setSequence(resultset.getString("sequence"));
            sequence.setSequenceOwner(resultset.getInt("owner_id"));
            sequenceForGivenUserid.add(sequence);
        }
        return sequenceForGivenUserid;
    }

    @Override
    public List<Sequence> search(String query, int ownerId) throws SQLException, ClassNotFoundException {
        List<Sequence> sequences = new ArrayList<>();
        String sql = "SELECT * FROM sequences WHERE (name LIKE ? OR sequence LIKE ?) AND owner_id=?";

        PreparedStatement preparedStatement = getConnection().prepareStatement(sql);
        preparedStatement.setString(1, "%" + query + "%");
        preparedStatement.setString(2, "%" + query + "%");
        preparedStatement.setInt(3, ownerId);

        ResultSet resultSet = preparedStatement.executeQuery();
        while (resultSet.next()) {
            Sequence sequence = new Sequence();
            sequence.setSeqId(resultSet.getInt("id"));
            sequence.setSequenceName(resultSet.getString("name"));
            sequence.setSequence(resultSet.getString("sequence"));
            sequence.setSequenceOwner(resultSet.getInt("owner_id"));
            sequences.add(sequence);
        }
        return sequences;
    }
    @Override
        public List<Sequence> search(String query) throws SQLException, ClassNotFoundException {
        List<Sequence> sequences = new ArrayList<>();
        String sql = "SELECT * FROM sequences WHERE (name LIKE ? OR sequence LIKE ?)";

        PreparedStatement preparedStatement = getConnection().prepareStatement(sql);
        preparedStatement.setString(1, "%" + query + "%");
        preparedStatement.setString(2, "%" + query + "%");

        ResultSet resultSet = preparedStatement.executeQuery();
        while (resultSet.next()) {
            Sequence sequence = new Sequence();
            sequence.setSeqId(resultSet.getInt("id"));
            sequence.setSequenceName(resultSet.getString("name"));
            sequence.setSequence(resultSet.getString("sequence"));
            sequence.setSequenceOwner(resultSet.getInt("owner_id"));
            sequences.add(sequence);
        }
        return sequences;
    }

}
