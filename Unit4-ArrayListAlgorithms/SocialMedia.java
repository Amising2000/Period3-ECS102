import java.util.*;
import java.io.*;

public class SocialMedia {
    // __________________________
    // - posts : ArrayList<String>
    // _______________________________________
    // + SocialMedia(filename : String) 1pts
    // + postsWithLength(minLength : int) : int 2pt
    // + postsWithHashtag(hashtag : String) : ArrayList<String> 2pt
    // + main(args : String[]) : void 5pts
    // ______________________________________________________
    // postsWithLength(minLength: int): int
    // Find the hashtag that is min  certain length
    // postsWithHashtag(hashtag: String): ArrayList<String>  
    // Find all posts that contain a specific hashtag.

    private ArrayList<String> posts;

    public SocialMedia(String filename){
        posts = FileOperator.getStringData(filename);
    }

    public int postsWithLength(int minLength){
        int count = 0;
        
        return count;
    }
}
