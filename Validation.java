class Validation {
    public boolean isValidEmail(String email) {
        return email != null && email.length() >= 15 && email.contains("@gmail.com");
    }
    public boolean isValidPassword(String password) {
        return password != null && password.length() >= 6;
    }
    public boolean isvalidMobile(String mobile){
        if(mobile==null||mobile.length()!=10){
            return false;
        }
        for(int i=0;i<mobile.length();i++){
            if(!Character.isDigit(mobile.charAt(i))){
                return false;
            }
        }
        return true;
    }
}
   