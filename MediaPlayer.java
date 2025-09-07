interface AudioPlayer{
	void playAudio(String song);
}

interface VideoPlayer{
	void playVideo(String movie);
}

class MediaPlayer implements AudioPlayer, VideoPlayer{
	String song;
	String movie;
	
	@Override
	public void playAudio(String song){
		System.out.println("Audio Playing: " + song);
	}
	
	@Override
	public void playVideo(String movie){
		System.out.println("Video Playing: " + movie);
	}
	
	public static void main(String[] args){
		MediaPlayer m1 = new MediaPlayer();
		m1.playAudio("Shape of You");
		m1.playVideo("Inception");	
	}
}