import re
import sys
from collections import Counter

def word_frequency(filename, top_n=10):
    try:
        with open(filename, 'r', encoding='utf-8') as f:
            # Đọc toàn bộ file và chuyển về chữ thường
            text = f.read().lower()
            # Tách từ và loại bỏ các ký tự đặc biệt (punctuation)
            words = re.findall(r'\b[a-z]+\b', text)
            counts = Counter(words)
            
            # In ra top 10 từ có tần suất cao nhất
            for i, (word, count) in enumerate(counts.most_common(top_n), 1):
                print(f"{i:2}. {word:12} {count}")
    except FileNotFoundError:
        print(f"Lỗi: Không tìm thấy file '{filename}'")

if __name__ == "__main__":
    if len(sys.argv) < 2:
        print("Sử dụng: python word_freq.py <path_to_input_file>")
    else:
        word_frequency(sys.argv[1])