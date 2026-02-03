package com.example.demo.dto;

public class UserResDTO {



        private String name;
        private String email;


        public UserResDTO( String email, String name) {
            this.email = email;
            this.name = name;
        }

        public  String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        @Override
        public String toString() {
            return "User{" +
                    "name='" + name + '\'' +
                    ", email='" + email + '\'' +
                    '}';
        }


        public String getEmail() {
            return email;
        }



}
