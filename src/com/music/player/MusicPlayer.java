package com.music.player;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class MusicPlayer {
	
	private List<Music> musicList;
	
	public MusicPlayer(boolean change) {
		if(change) {
			musicList = new LinkedList<Music>();
			
		} else {
			musicList = new ArrayList<Music>();
		}
	}
	
	public void removeMusic(int idx) {
		musicList.remove(idx - 1);
		
	}
	
	
	
	public Connection addMusic(
			Connection conn
			, String vocal
			, String title
			, String releaseComp
			, String releaseDate) throws Exception {
		conn.setAutoCommit(false);
		StringBuffer sb = new StringBuffer();
		sb.append(" INSERT INTO MUSIC (MUSIC_NO, TITLE, VOCAL) ");
		sb.append(" VALUES (SEQ_MUSIC.NEXTVAL, ?, ?) ");
		PreparedStatement stmt = conn.prepareStatement(sb.toString());
		stmt.setObject(1, title);
		stmt.setObject(2, vocal);
		stmt.executeUpdate();
		sb = new StringBuffer();
		sb.append(" INSERT INTO MUSIC_DETAIL (MUSIC_DETAIL_NO, RELEASE_COMP, RELEASE_DATE, MUSIC_NO) ");
		sb.append(" VALUES (SEQ_MUSIC_DETAIL.NEXTVAL, ?, ?, SEQ_MUSIC.CURRVAL) ");
		stmt = conn.prepareStatement(sb.toString());
		stmt.setObject(1, releaseComp);
		stmt.setObject(2, releaseDate);
		stmt.executeUpdate();
		return conn;	
	}
	
	public List<Music> getMusicList(Connection conn){
		try {
			Statement stmt = conn.createStatement();
			StringBuffer sb = new StringBuffer();
			sb.append(" SELECT  M.MUSIC_NO");
			sb.append("         ,M.TITLE");
			sb.append("         ,M.VOCAL");
			sb.append("         ,D.RELEASE_COMP");
			sb.append("         ,TO_CHAR(D.RELEASE_DATE, 'YYYY/MM/DD') AS RELEASE_DATE");
			sb.append(" FROM MUSIC M");
			sb.append(" INNER JOIN MUSIC_DETAIL D ");
			sb.append(" ON M.MUSIC_NO = D.MUSIC_NO ");
			sb.append(" ORDER BY D.RELEASE_DATE DESC ");
			ResultSet rs = stmt.executeQuery(sb.toString());
			musicList.clear();
			while(rs.next()) {
				Music music = new Music();
				music.setMusicNo(rs.getString("MUSIC_NO"));
				music.setVocal(rs.getString("VOCAL"));
				music.setTitle(rs.getString("TITLE"));
				music.setReleaseComp(rs.getString("RELEASE_COMP"));
				music.setReleaseDate(rs.getString("RELEASE_DATE"));
				musicList.add(music);
			}
				
		
		} catch(Exception e) {
			e.printStackTrace();
		}
		
		
		return musicList;
		
	}
	
	public int deleteMusic(Connection conn, int musicNo) {
			int result = 0;
		try {
			conn.setAutoCommit(false);
			StringBuffer sb = new StringBuffer(); 
			sb.append(" DELETE FROM ");
			sb.append(" MUSIC ");
			sb.append(" WHERE MUSIC_NO = ? ");
			PreparedStatement stmt = conn.prepareStatement(sb.toString());
			stmt.setObject(1, musicNo);
			result = stmt.executeUpdate();
			
			if(result > 0) {
				System.out.println("삭제 성공");
			}else {
				System.out.println("삭제 실패");
			}
			
			
			
		} catch(Exception e) {
			e.printStackTrace();
		}
		
		return result;
	}
	
	
	
	

}
