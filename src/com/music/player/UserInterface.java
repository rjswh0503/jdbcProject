package com.music.player;

import java.sql.Connection;
import java.util.List;
import java.util.Scanner;

import com.music.jdbc.OracleConnection;

public class UserInterface {

	private Connection conn;
	private Scanner scanner;
	private MusicPlayer mp;

	public UserInterface() {
		conn = OracleConnection.getConeection();
		scanner = new Scanner(System.in);
		mp = new MusicPlayer(false);

	}

	public void start() {

		while (true) {
			System.out.println("==============================");
			System.out.println("글로벌 뮤직타운에 오신것을 환영합니다.");
			System.out.println("1>뮤직 등록");
			System.out.println("2>뮤직 조회");
			System.out.println("3>뮤직 삭제");
			System.out.println("4>뮤직 수정");
			String menu = scanner.nextLine();
			if ("1".equals(menu)) {
				addMusic();
			}
			if ("2".equals(menu)) {
				showMusic();
			}
			if ("3".equals(menu)) {
				deleteMusic();
			}
			if ("4".equals(menu)) {

			}
			System.out.println();
		}
	}

	private void addMusic() {
		try {
			System.out.println("==============================");
			System.out.println("가수명?");
			String singer = scanner.nextLine();
			System.out.println("곡명?");
			String title = scanner.nextLine();
			System.out.println("발매사?");
			String releasComp = scanner.nextLine();
			System.out.println("발매일?");
			String releasDate = scanner.nextLine();
			conn = mp.addMusic(conn, singer, title, releasComp, releasDate);
			System.out.println("등록하시겠습니까(y/n)?");
			String insertYN = scanner.nextLine();
			if ("y".equals(insertYN)) {
				conn.commit();
			} else {
				conn.rollback();
			}
		} catch (Exception e) {
			e.printStackTrace();
			try {
				conn.rollback();
			} catch (Exception e1) {
				e1.printStackTrace();
			}
		}
	}

	private void showMusic() {
		System.out.println("========================================");
		List<Music> musicList = mp.getMusicList(conn);
		for (int i = 0; i < musicList.size(); i++) {
			Music music = musicList.get(i);
			System.out.printf("[%s] %s (%s, %s, %s)", music.getMusicNo(), music.getTitle(), music.getVocal(),
					music.getReleaseComp(), music.getReleaseDate());
			System.out.println();
		}
	}

	private void deleteMusic() {

		Music selected = null;

		try {
			System.out.println("================================");
			List<Music> musicList = mp.getMusicList(conn);

			for (int i = 0; i < musicList.size(); i++) {
				Music music = musicList.get(i);
				System.out.printf("[%s] %s (%s, %s, %s)", music.getMusicNo(), music.getTitle(), music.getVocal(),
						music.getReleaseComp(), music.getReleaseDate());
				System.out.println();
			}

			System.out.println("몇 번을 삭제하시겠습니까?");
			int choice = scanner.nextInt();

			for (Music m : musicList) {
				if (Integer.parseInt(m.getMusicNo()) == choice) {
					selected = m;
					break;
				}
			}

			if (selected != null) {
				int musicNo = Integer.parseInt(selected.getMusicNo());
				System.out.println(selected.getMusicNo() + "번 을 삭제하시겠습니까?");
				String insertYN = scanner.next();

				System.out.println("--- 삭제 직전 데이터 확인 ---");
				System.out.println("사용자가 입력한 번호(choice): " + choice);
				System.out.println("리스트에서 꺼낸 진짜 PK(musicNo): " + musicNo);

				switch (insertYN) {
				case "y":
					mp.deleteMusic(conn, musicNo);
					System.out.println("삭제를 완료했습니다." + musicList);
					
					conn.commit();
					break;
				case "n":
					System.out.println("삭제 취소했습니다.");
					conn.rollback();
				}

			}

		} catch (Exception e) {
			e.printStackTrace();

		}

	}

}
