import Link from "next/link";




export default function RootLayout({ children }) {
  return (
    <>    
       -------------------/user_login_form layout start---------------------<br/>
        
        {children}

        <h6>All right reserved </h6>
        -------------------/user_login_form layout end  ---------------------<br/>
     </>
  );
}
