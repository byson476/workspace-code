import Footer from "@/components/footer";
import Header from "@/components/header";
import Navigation from "@/components/navigation";
import "@/styles/styles.css";
import "@/styles/user.css";
export const metadata = {
  title: {
    template: '%s | 사용자 관리',
    default: '사용자 관리',
  },
  // 다른 메타 정보들 (예: description, openGraph 등)을 추가할 수 있습니다.
  description: '사용자를 관리하는 페이지입니다.',
};
export const viewport = {
  // <meta name="viewport" content="width=device-width, initial-scale=1.0" /> 에 해당
  // viewport는 기본적으로 설정되지만, 명시적으로 설정할 수 있습니다.
  width: "device-width",
  initialScale: 1.0,
};
export default function RootLayout({ children }) {
  return (
  <html lang="ko">
      <body>
        <div id="container">
         
            <Header />
            <Navigation />
            <div id="wrapper">
              <div id="content">
                {children}
              </div>
            </div>
            <Footer />
         
        </div>
      </body>
    </html>
  );
}
